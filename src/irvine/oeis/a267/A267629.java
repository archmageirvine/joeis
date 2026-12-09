package irvine.oeis.a267;

import irvine.oeis.BalancedNeighborPathArray;

/**
 * A267629 T(n,k)=Number of nXk arrays containing k copies of 0..n-1 with every element equal to or 1 greater than any west neighbor modulo n and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A267629 extends BalancedNeighborPathArray {

  /** Construct the sequence. */
  public A267629() {
    super(Direction.WEST);
  }
}
