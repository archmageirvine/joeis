package irvine.math.partition;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts words whose positive letter counts are nonincreasing at every prefix.
 * The alphabet is ordered; letter counts of zero are ignored.
 * @author Gregory Morse
 */
public final class PrefixCountWords {

  private final Map<List<Integer>, Z> mCache = new HashMap<>();

  private PrefixCountWords() {
  }

  private Z count(final List<Integer> shape) {
    final int size = shape.size();
    if (size == 0) {
      return Z.ONE;
    }
    final Z cached = mCache.get(shape);
    if (cached != null) {
      return cached;
    }
    int ones = size;
    while (ones > 0 && shape.get(ones - 1) == 1) {
      --ones;
    }
    // The last letter was either a new letter among the trailing ones,
    // or an increment at the end of one of the larger equal-count blocks.
    Z total = ones == size ? Z.ZERO : count(shape.subList(0, size - 1)).multiply(size - ones);
    for (int k = 0; k < ones; ++k) {
      final int part = shape.get(k);
      if (k + 1 == size || part != shape.get(k + 1)) {
        final List<Integer> previous = new ArrayList<>(shape);
        previous.set(k, part - 1);
        total = total.add(count(previous));
      }
    }
    mCache.put(shape, total);
    return total;
  }

  private static Z sum(final int n, final int alphabet, final boolean allUsed) {
    if (n == 0) {
      return !allUsed || alphabet == 0 ? Z.ONE : Z.ZERO;
    }
    if (alphabet == 0 || allUsed && n < alphabet) {
      return Z.ZERO;
    }
    final PrefixCountWords counter = new PrefixCountWords();
    final IntegerPartition partitions = new IntegerPartition(n, alphabet);
    final Z[] choices = new Z[Math.min(n, alphabet) + 1];
    Z total = Z.ZERO;
    int[] columns;
    while ((columns = partitions.next()) != null) {
      if (allUsed && columns[0] != alphabet) {
        continue;
      }
      final List<Integer> rows = new ArrayList<>();
      for (final int part : IntegerPartition.dual(columns)) {
        rows.add(part);
      }
      Z count = counter.count(rows);
      if (!allUsed) {
        final int used = rows.size();
        if (choices[used] == null) {
          choices[used] = Binomial.binomial(alphabet, used);
        }
        count = count.multiply(choices[used]);
      }
      total = total.add(count);
    }
    return total;
  }

  /**
   * Count words using an arbitrary subset of the alphabet.
   * @param n word length
   * @param alphabet size of the ordered alphabet
   * @return the number of words
   */
  public static Z unrestricted(final int n, final int alphabet) {
    return sum(n, alphabet, false);
  }

  /**
   * Count words using the entire alphabet.
   * @param n word length
   * @param alphabet size of the ordered alphabet
   * @return the number of words
   */
  public static Z surjective(final int n, final int alphabet) {
    return sum(n, alphabet, true);
  }

  /**
   * Count words in which every letter has the same specified multiplicity.
   * @param multiplicity occurrences of each letter
   * @param alphabet size of the ordered alphabet
   * @return the number of words
   */
  public static Z balanced(final int multiplicity, final int alphabet) {
    return multiplicity == 0 ? Z.ONE : new PrefixCountWords().count(Collections.nCopies(alphabet, multiplicity));
  }
}
