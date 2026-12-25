package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193980 Mirror of the triangle A193979.
 * @author Gregory Morse
 */
public class A193980 extends Transpose {

  /** Construct the sequence. */
  public A193980() {
    super(new A193979());
  }
}
