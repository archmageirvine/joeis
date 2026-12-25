package irvine.oeis.a308;

import irvine.oeis.base.SelfConcatenationSum;

/**
 * A308092 The sum of the first n terms of the sequence is the concatenation of the first n bits of the sequence read as binary, with a(1) = 1.
 * @author Gregory Morse
 */
public class A308092 extends SelfConcatenationSum {

  /** Construct the sequence. */
  public A308092() {
    super(2, 1);
  }
}
