package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193795 Mirror of the triangle A193794.
 * @author Gregory Morse
 */
public class A193795 extends Transpose {

  /** Construct the sequence. */
  public A193795() {
    super(new A193794());
  }
}
