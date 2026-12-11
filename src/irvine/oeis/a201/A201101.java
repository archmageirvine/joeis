package irvine.oeis.a201;

import irvine.oeis.BalancedMonotoneArray;

/**
 * A201101 T(n,k)=Number of nXk 0..7 arrays with every row and column nondecreasing rightwards and downwards, and the number of instances of each value within one of each other.
 * @author Gregory Morse
 */
public class A201101 extends BalancedMonotoneArray {

  /** Construct the sequence. */
  public A201101() {
    super(8);
  }
}
