package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;

/**
 * A206512 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the number of clockwise edge increases in 2X2 subblocks nondecreasing rightwards and downwards.
 * @author Gregory Morse
 */
public class A206512 extends ClockwiseBlockArray {

  /** Construct the sequence. */
  public A206512() {
    super(3, Rule.MONOTONE);
  }
}
