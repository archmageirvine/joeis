package irvine.oeis.a365;

import irvine.math.z.Z;

/**
 * A365658 Triangle read by rows where T(n,k) is the number of integer partitions of n with k distinct possible sums of nonempty submultisets.
 * @author Gregory Morse
 */
public class A365658 extends A365543 {

  /** Construct the sequence. */
  public A365658() {
    super(1, false, 1, 0);
  }

  @Override
  protected boolean include(final Z sums, final int k) {
    return sums.bitCount() == k + 1;
  }
}
