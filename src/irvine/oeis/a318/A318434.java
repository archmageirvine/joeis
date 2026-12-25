package irvine.oeis.a318;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A318434 Number of ways to split the integer partition with Heinz number n into consecutive subsequences with equal sums.
 * @author Gregory Morse
 */
public class A318434 extends HeinzWords {

  /** Construct the sequence. */
  public A318434() {
    super(A318434::count);
  }

  private static Z count(final int[] p) {
    if (p.length == 0) {
      return Z.ONE;
    }
    final long sum = Arrays.stream(p).asLongStream().sum();
    long first = 0;
    long count = 0;
    for (int k = 0; k < p.length; ++k) {
      first += p[k];
      if (sum % first == 0) {
        long block = 0;
        for (int j = k + 1; j < p.length; ++j) {
          block += p[j];
          if (block == first) {
            block = 0;
          } else if (block > first) {
            break;
          }
        }
        if (block == 0) {
          ++count;
        }
      }
    }
    return Z.valueOf(count);
  }
}
