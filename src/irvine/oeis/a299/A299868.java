package irvine.oeis.a299;

import irvine.oeis.base.SelfConcatenationSum;

/**
 * A299868 The sum of the first n terms of the sequence is the concatenation of the first n digits of the sequence, and a(1) = 5.
 * @author Gregory Morse
 */
public class A299868 extends SelfConcatenationSum {

  /** Construct the sequence. */
  public A299868() {
    super(10, 5);
  }
}
