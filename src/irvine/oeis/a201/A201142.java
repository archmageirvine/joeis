package irvine.oeis.a201;

import irvine.oeis.BalancedMonotoneArray;

/**
 * A201142 T(n,k)=Number of nXk 0..5 arrays with every row and column nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A201142 extends BalancedMonotoneArray {

  /** Construct the sequence. */
  public A201142() {
    super(6);
  }
}
