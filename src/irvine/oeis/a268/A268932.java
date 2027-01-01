package irvine.oeis.a268;

import irvine.oeis.triangle.Transpose;

/**
 * A268932 Transpose of A268931.
 * @author Gregory Morse
 */
public class A268932 extends Transpose {

  /** Construct the sequence. */
  public A268932() {
    super(1, new A268931());
  }
}
