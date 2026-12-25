package irvine.oeis.a299;

import irvine.oeis.base.SelfConcatenationSum;

/**
 * A299867 The sum of the first n terms of the sequence is the concatenation of the first n digits of the sequence, and a(1) = 4.
 * @author Gregory Morse
 */
public class A299867 extends SelfConcatenationSum {

  /** Construct the sequence. */
  public A299867() {
    super(10, 4);
  }
}
