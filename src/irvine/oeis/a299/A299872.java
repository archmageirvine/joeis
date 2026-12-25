package irvine.oeis.a299;

import irvine.oeis.base.SelfConcatenationSum;

/**
 * A299872 The sum of the first n terms of the sequence is the concatenation of the first n digits of the sequence, and a(1) = 9.
 * @author Gregory Morse
 */
public class A299872 extends SelfConcatenationSum {

  /** Construct the sequence. */
  public A299872() {
    super(10, 9);
  }
}
