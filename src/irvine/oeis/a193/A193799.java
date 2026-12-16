package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193799 Mirror of the triangle A193798.
 * @author Gregory Morse
 */
public class A193799 extends Transpose {

  /** Construct the sequence. */
  public A193799() {
    super(new A193798());
  }
}
