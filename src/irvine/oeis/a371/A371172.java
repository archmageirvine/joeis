package irvine.oeis.a371;

import irvine.oeis.PartitionDivisorCounts;

/**
 * A371172 Number of integer partitions of n with as many submultisets as distinct divisors of parts.
 * @author Gregory Morse
 */
public class A371172 extends PartitionDivisorCounts {

  /** Construct the sequence. */
  public A371172() {
    super(0, false, p -> {
      final int target = divisors(p);
      int count = 1;
      for (int k = 0; k < p.length; ) {
        final int start = k++;
        while (k < p.length && p[k] == p[start]) {
          ++k;
        }
        final int choices = k - start + 1;
        if (count > target / choices) {
          return false;
        }
        count *= choices;
      }
      return count == target;
    });
  }
}
