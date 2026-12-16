package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193954 Mirror of the triangle A193953.
 * @author Gregory Morse
 */
public class A193954 extends Transpose {

  /** Construct the sequence. */
  public A193954() {
    super(new A193953());
  }
}
