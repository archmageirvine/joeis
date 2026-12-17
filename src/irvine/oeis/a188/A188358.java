package irvine.oeis.a188;

import irvine.oeis.triangle.AdjacentPairSumArray;

/**
 * A188358 T(n,k)=Number of arrangements of n+1 numbers x(i) in -k..k with the sum of x(i)*x(i+1) equal to zero.
 * @author Gregory Morse
 */
public class A188358 extends AdjacentPairSumArray {

  /** Construct the sequence. */
  public A188358() {
    super(Rule.PRODUCT);
  }
}
