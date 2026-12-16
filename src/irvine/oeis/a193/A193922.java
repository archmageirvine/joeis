package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193922 Mirror of the triangle A193921.
 * @author Gregory Morse
 */
public class A193922 extends Transpose {

  /** Construct the sequence. */
  public A193922() {
    super(new A193921());
  }
}
