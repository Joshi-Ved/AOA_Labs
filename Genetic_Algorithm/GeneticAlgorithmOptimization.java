import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

public class GeneticAlgorithmOptimization {
    private static final int GENE_BITS = 6;
    private static final int MAX_GENE_VALUE = (1 << GENE_BITS) - 1;
    private static final int POPULATION_SIZE = 12;
    private static final int GENERATIONS = 20;
    private static final int TOURNAMENT_SIZE = 3;
    private static final int ELITE_COUNT = 2;
    private static final double CROSSOVER_RATE = 0.80;
    private static final double MUTATION_RATE = 0.05;

    static class Individual {
        int gene;
        double fitness;

        Individual(int gene) {
            this.gene = gene;
        }
    }

    static double fitnessFunction(int x) {
        return -Math.pow(x - 42, 2) + 1764;
    }

    static String toBinary(int value, int width) {
        String binary = Integer.toBinaryString(value);
        if (binary.length() >= width) {
            return binary;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = binary.length(); i < width; i++) {
            sb.append('0');
        }
        sb.append(binary);
        return sb.toString();
    }

    static void evaluatePopulation(Individual[] population) {
        for (Individual individual : population) {
            individual.fitness = fitnessFunction(individual.gene);
        }
    }

    static void sortByFitnessDescending(Individual[] population) {
        Arrays.sort(population, Comparator.comparingDouble((Individual i) -> i.fitness).reversed());
    }

    static double averageFitness(Individual[] population) {
        double total = 0;
        for (Individual individual : population) {
            total += individual.fitness;
        }
        return total / population.length;
    }

    static Individual tournamentSelect(Individual[] population, Random random) {
        Individual best = null;
        for (int i = 0; i < TOURNAMENT_SIZE; i++) {
            Individual candidate = population[random.nextInt(population.length)];
            if (best == null || candidate.fitness > best.fitness) {
                best = candidate;
            }
        }
        return best;
    }

    static int crossover(int parentA, int parentB, Random random) {
        if (random.nextDouble() > CROSSOVER_RATE) {
            return random.nextBoolean() ? parentA : parentB;
        }

        int point = 1 + random.nextInt(GENE_BITS - 1);
        int lowerMask = (1 << point) - 1;
        int upperMask = ~lowerMask;
        return (parentA & upperMask) | (parentB & lowerMask);
    }

    static int mutate(int gene, Random random) {
        int mutated = gene;
        for (int bit = 0; bit < GENE_BITS; bit++) {
            if (random.nextDouble() < MUTATION_RATE) {
                mutated ^= (1 << bit);
            }
        }
        return Math.max(0, Math.min(MAX_GENE_VALUE, mutated));
    }

    public static void main(String[] args) {
        Random random = new Random(42);

        Individual[] population = new Individual[POPULATION_SIZE];
        for (int i = 0; i < POPULATION_SIZE; i++) {
            population[i] = new Individual(random.nextInt(MAX_GENE_VALUE + 1));
        }

        System.out.println("Genetic Algorithm Optimization");
        System.out.println("------------------------------");
        System.out.println("Objective: maximize f(x) = -(x - 42)^2 + 1764 for x in [0, 63]");
        System.out.println();
        System.out.printf("| %-3s | %-5s | %-10s | %-10s | %-8s |%n", "Gen", "BestX", "BestFitness", "AvgFitness", "BestGene");
        System.out.println("+-----+-------+------------+------------+----------+");

        for (int generation = 0; generation <= GENERATIONS; generation++) {
            evaluatePopulation(population);
            sortByFitnessDescending(population);

            Individual best = population[0];
            double avg = averageFitness(population);

            System.out.printf(
                "| %-3d | %-5d | %-10.2f | %-10.2f | %-8s |%n",
                generation,
                best.gene,
                best.fitness,
                avg,
                toBinary(best.gene, GENE_BITS)
            );

            if (generation == GENERATIONS) {
                break;
            }

            Individual[] nextPopulation = new Individual[POPULATION_SIZE];

            for (int i = 0; i < ELITE_COUNT; i++) {
                nextPopulation[i] = new Individual(population[i].gene);
            }

            for (int i = ELITE_COUNT; i < POPULATION_SIZE; i++) {
                Individual parentA = tournamentSelect(population, random);
                Individual parentB = tournamentSelect(population, random);
                int childGene = crossover(parentA.gene, parentB.gene, random);
                childGene = mutate(childGene, random);
                nextPopulation[i] = new Individual(childGene);
            }

            population = nextPopulation;
        }

        evaluatePopulation(population);
        sortByFitnessDescending(population);
        Individual globalBest = population[0];

        System.out.println("+-----+-------+------------+------------+----------+");
        System.out.println();
        System.out.println("Best solution found:");
        System.out.println("x = " + globalBest.gene);
        System.out.println("fitness = " + globalBest.fitness);
        System.out.println("gene = " + toBinary(globalBest.gene, GENE_BITS));
    }
}
