package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193797 Mirror of the triangle A193796.
 * @author Gregory Morse
 */
public class A193797 extends Transpose {

  /** Construct the sequence. */
  public A193797() {
    super(new A193796());
  }
}
