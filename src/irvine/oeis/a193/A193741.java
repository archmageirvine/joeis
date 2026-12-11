package irvine.oeis.a193;

import irvine.oeis.triangle.ReversedRowTriangle;

/**
 * A193741 Mirror of the triangle A193740.
 * @author Gregory Morse
 */
public class A193741 extends ReversedRowTriangle {

  /** Construct the sequence. */
  public A193741() {
    super(new A193740());
  }
}
