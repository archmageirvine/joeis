package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193822 Mirror of the triangle A193821.
 * @author Gregory Morse
 */
public class A193822 extends Transpose {

  /** Construct the sequence. */
  public A193822() {
    super(new A193821());
  }
}
