package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193851 Mirror of the triangle A193850.
 * @author Gregory Morse
 */
public class A193851 extends Transpose {

  /** Construct the sequence. */
  public A193851() {
    super(new A193850());
  }
}
