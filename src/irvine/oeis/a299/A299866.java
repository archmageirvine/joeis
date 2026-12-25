package irvine.oeis.a299;

import irvine.oeis.base.SelfConcatenationSum;

/**
 * A299866 The sum of the first n terms of the sequence is the concatenation of the first n digits of the sequence, a(1) = 3.
 * @author Gregory Morse
 */
public class A299866 extends SelfConcatenationSum {

  /** Construct the sequence. */
  public A299866() {
    super(10, 3);
  }
}
