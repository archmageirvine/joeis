package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193896 Mirror of the triangle A193895.
 * @author Gregory Morse
 */
public class A193896 extends Transpose {

  /** Construct the sequence. */
  public A193896() {
    super(new A193895());
  }
}
