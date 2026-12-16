package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193793 Mirror of the triangle A193792.
 * @author Gregory Morse
 */
public class A193793 extends Transpose {

  /** Construct the sequence. */
  public A193793() {
    super(new A193792());
  }
}
