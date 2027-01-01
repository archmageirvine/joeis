package irvine.oeis.a268;

import irvine.oeis.triangle.Transpose;

/**
 * A268729 Transpose of A268728.
 * @author Gregory Morse
 */
public class A268729 extends Transpose {

  /** Construct the sequence. */
  public A268729() {
    super(1, new A268728());
  }
}
