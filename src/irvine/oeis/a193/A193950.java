package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193950 Mirror of the triangle A193949.
 * @author Gregory Morse
 */
public class A193950 extends Transpose {

  /** Construct the sequence. */
  public A193950() {
    super(new A193949());
  }
}
