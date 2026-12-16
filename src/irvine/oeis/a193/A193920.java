package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193920 Mirror of the triangle A193919.
 * @author Gregory Morse
 */
public class A193920 extends Transpose {

  /** Construct the sequence. */
  public A193920() {
    super(new A193919());
  }
}
