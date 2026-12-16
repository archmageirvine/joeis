package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193916 Mirror of the triangle A193915.
 * @author Gregory Morse
 */
public class A193916 extends Transpose {

  /** Construct the sequence. */
  public A193916() {
    super(new A193915());
  }
}
