package irvine.oeis.a299;

import irvine.oeis.base.SelfConcatenationSum;

/**
 * A299871 The sum of the first n terms of the sequence is the concatenation of the first n digits of the sequence, and a(1) = 8.
 * @author Gregory Morse
 */
public class A299871 extends SelfConcatenationSum {

  /** Construct the sequence. */
  public A299871() {
    super(10, 8);
  }
}
