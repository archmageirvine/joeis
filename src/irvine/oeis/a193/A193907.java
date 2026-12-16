package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193907 Mirror of the triangle A193906.
 * @author Gregory Morse
 */
public class A193907 extends Transpose {

  /** Construct the sequence. */
  public A193907() {
    super(new A193906());
  }
}
