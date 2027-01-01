package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A391620 Number of integer partitions of n &gt; 0 that are not the first sums of any composition with all parts &gt; 1.
 * @author Gregory Morse
 */
public class A391620 extends LambdaSequence {

  /** Construct the sequence. */
  public A391620() {
    // In increasing order, start at 2 and subtract the preceding part of
    // the composition from each sum. This works iff the least sum is >= 4.
    super(1, n -> partitions(n - 1).add(partitions(n - 2)).subtract(partitions(n - 4)).subtract(partitions(n - 5)).add(partitions(n - 6)));
  }

  private static Z partitions(final long n) {
    return n < 0 ? Z.ZERO : Functions.PARTITIONS.z(n);
  }
}
