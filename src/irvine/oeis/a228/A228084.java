package irvine.oeis.a228;

import irvine.oeis.triangle.Transpose;

/**
 * A228084 Transpose of A228083.
 * @author Gregory Morse
 */
public class A228084 extends Transpose {

  /** Construct the sequence. */
  public A228084() {
    super(1, new A228083());
  }
}
