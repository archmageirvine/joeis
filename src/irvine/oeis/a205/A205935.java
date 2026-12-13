package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;

/**
 * A205935 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with the number of clockwise edge increases in 2X2 subblocks nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A205935 extends ClockwiseBlockArray {

  /** Construct the sequence. */
  public A205935() {
    super(4, Rule.MONOTONE);
  }
}
