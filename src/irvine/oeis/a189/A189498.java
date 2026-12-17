package irvine.oeis.a189;

import irvine.oeis.triangle.AdjacentPairSumArray;

/**
 * A189498 T(n,k)=Number of arrangements of n+1 nonzero numbers x(i) in -k..k with the sum of floor(x(i)/x(i+1)) equal to zero.
 * @author Gregory Morse
 */
public class A189498 extends AdjacentPairSumArray {

  /** Construct the sequence. */
  public A189498() {
    super(Rule.FLOOR);
  }
}
