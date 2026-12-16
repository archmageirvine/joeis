package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193952 Mirror of the triangle A193951.
 * @author Gregory Morse
 */
public class A193952 extends Transpose {

  /** Construct the sequence. */
  public A193952() {
    super(new A193951());
  }
}
