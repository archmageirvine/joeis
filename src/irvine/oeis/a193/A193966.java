package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193966 Mirror of the triangle A193965.
 * @author Gregory Morse
 */
public class A193966 extends Transpose {

  /** Construct the sequence. */
  public A193966() {
    super(new A193965());
  }
}
