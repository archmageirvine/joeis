package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193898 Mirror of the triangle A193897.
 * @author Gregory Morse
 */
public class A193898 extends Transpose {

  /** Construct the sequence. */
  public A193898() {
    super(new A193897());
  }
}
