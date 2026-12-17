package irvine.oeis.a188;

import irvine.oeis.triangle.AdjacentPairSumArray;

/**
 * A188249 T(n,k)=Number of arrangements of n+2 nonzero numbers x(i) in -k..k with the sum of x(i)*x(i+1) equal to zero.
 * @author Gregory Morse
 */
public class A188249 extends AdjacentPairSumArray {

  /** Construct the sequence. */
  public A188249() {
    super(Rule.NONZERO_PRODUCT);
  }
}
