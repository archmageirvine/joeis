package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193909 Mirror of the triangle A193908.
 * @author Gregory Morse
 */
public class A193909 extends Transpose {

  /** Construct the sequence. */
  public A193909() {
    super(new A193908());
  }
}
