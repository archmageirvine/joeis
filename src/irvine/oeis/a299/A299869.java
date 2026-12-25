package irvine.oeis.a299;

import irvine.oeis.base.SelfConcatenationSum;

/**
 * A299869 The sum of the first n terms of the sequence is the concatenation of the first n digits of the sequence, and a(1) = 6.
 * @author Gregory Morse
 */
public class A299869 extends SelfConcatenationSum {

  /** Construct the sequence. */
  public A299869() {
    super(10, 6);
  }
}
