package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193972 Mirror of the triangle A193971.
 * @author Gregory Morse
 */
public class A193972 extends Transpose {

  /** Construct the sequence. */
  public A193972() {
    super(new A193971());
  }
}
