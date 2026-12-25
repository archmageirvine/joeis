package irvine.oeis.a300;

import irvine.oeis.base.SelfConcatenationSum;

/**
 * A300000 The sum of the first n terms of the sequence is the concatenation of the first n digits of the sequence, with a(1) = 1.
 * @author Gregory Morse
 */
public class A300000 extends SelfConcatenationSum {

  /** Construct the sequence. */
  public A300000() {
    super(10, 1);
  }
}
