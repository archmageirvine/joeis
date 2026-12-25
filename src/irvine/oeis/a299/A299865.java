package irvine.oeis.a299;

import irvine.oeis.base.SelfConcatenationSum;

/**
 * A299865 The sum of the first n terms of the sequence is the concatenation of the first n digits of the sequence, and a(1) = 2.
 * @author Gregory Morse
 */
public class A299865 extends SelfConcatenationSum {

  /** Construct the sequence. */
  public A299865() {
    super(10, 2);
  }
}
