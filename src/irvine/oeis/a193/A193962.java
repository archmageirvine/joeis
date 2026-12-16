package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193962 Mirror of the triangle A193961.
 * @author Gregory Morse
 */
public class A193962 extends Transpose {

  /** Construct the sequence. */
  public A193962() {
    super(new A193961());
  }
}
