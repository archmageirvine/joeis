package irvine.oeis.a267;

import irvine.oeis.BalancedNeighborPathArray;

/**
 * A267836 T(n,k)=Number of nXk arrays containing k copies of 0..n-1 with every element equal to or 1 greater than any northeast neighbor modulo n and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A267836 extends BalancedNeighborPathArray {

  /** Construct the sequence. */
  public A267836() {
    super(Direction.NORTHEAST);
  }
}
