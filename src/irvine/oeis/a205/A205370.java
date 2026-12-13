package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;

/**
 * A205370 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with the number of clockwise edge increases in every 2X2 subblock the same.
 * @author Gregory Morse
 */
public class A205370 extends ClockwiseBlockArray {

  /** Construct the sequence. */
  public A205370() {
    super(4, Rule.CONSTANT);
  }
}
