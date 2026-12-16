package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193905 Mirror of the triangle A193904.
 * @author Gregory Morse
 */
public class A193905 extends Transpose {

  /** Construct the sequence. */
  public A193905() {
    super(new A193904());
  }
}
