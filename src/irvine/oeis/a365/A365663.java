package irvine.oeis.a365;

import irvine.math.z.Z;

/**
 * A365663 Triangle read by rows where T(n,k) is the number of strict integer partitions of n without a subset summing to k.
 * @author Gregory Morse
 */
public class A365663 extends A365543 {

  /** Construct the sequence. */
  public A365663() {
    super(2, true, 1, 1);
  }

  @Override
  protected boolean include(final Z sums, final int k) {
    return !sums.testBit(k);
  }
}
