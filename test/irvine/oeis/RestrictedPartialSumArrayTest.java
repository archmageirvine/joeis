package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.RestrictedPartialSumArray.Mode;
import irvine.oeis.RestrictedPartialSumArray.Rule;
import junit.framework.TestCase;

/**
 * Test the partial sum restrictions by enumerating short words.
 * @author Gregory Morse
 */
public class RestrictedPartialSumArrayTest extends TestCase {

  private long count(final int[] word, final int i, final int max, final Rule rule, final boolean distinct) {
    if (i < word.length) {
      long sum = 0;
      for (int k = 1; k <= max; ++k) {
        if (!distinct || i == 0 || k != word[i - 1]) {
          word[i] = k;
          sum += count(word, i + 1, max, rule, distinct);
        }
      }
      return sum;
    }
    int left = 0;
    int right = 0;
    for (int j = 0; j < word.length; ++j) {
      left += word[j];
      right += word[word.length - j - 1];
      if (rule == Rule.DIVISIBLE ? left % 2 != 0 && left % 3 != 0
        : Z.valueOf(left).isPrime() || (rule == Rule.BOTH && Z.valueOf(right).isPrime())) {
        return 0;
      }
    }
    return 1;
  }

  public void testWords() {
    for (final Rule rule : Rule.values()) {
      for (final boolean distinct : new boolean[] {false, true}) {
        for (int max = 3; max <= 5; ++max) {
          final Sequence seq = new RestrictedPartialSumArray(Mode.ALPHABET, max, rule, distinct, 2, 3);
          for (int n = 1; n <= 5; ++n) {
            assertEquals(count(new int[n], 0, max, rule, distinct), seq.next().longValueExact());
          }
        }
      }
    }
  }
}
