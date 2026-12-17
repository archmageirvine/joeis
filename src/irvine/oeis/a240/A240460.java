package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;

/**
 * A240460 T(n,k)=Number of nXk 0..3 arrays with no element equal to one plus the sum of elements to its left or three plus the sum of the elements above it or one plus the sum of the elements diagonally to its northwest, modulo 4.
 * @author Gregory Morse
 */
public class A240460 extends ResiduePrefixSumStrip {

  /** Construct the sequence. */
  public A240460() {
    super(4, 1, 3, 1);
  }
}
