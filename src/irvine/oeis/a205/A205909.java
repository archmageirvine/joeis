package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;

/**
 * A205909 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the number of clockwise edge increases in every 2X2 subblock the same.
 * @author Gregory Morse
 */
public class A205909 extends ClockwiseBlockArray {

  /** Construct the sequence. */
  public A205909() {
    super(3, Rule.CONSTANT);
  }
}
