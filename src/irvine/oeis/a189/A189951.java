package irvine.oeis.a189;

import irvine.oeis.triangle.AdjacentPairSumArray;

/**
 * A189951 T(n,k)=1/4 the number of arrangements of n+1 nonzero numbers x(i) in -k..k with the sum of sign(x(i))*(|x(i)| mod x(i+1)) equal to zero.
 * @author Gregory Morse
 */
public class A189951 extends AdjacentPairSumArray {

  /** Construct the sequence. */
  public A189951() {
    super(Rule.REMAINDER);
  }
}
