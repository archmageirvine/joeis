package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193998 Mirror of the triangle A193997.
 * @author Gregory Morse
 */
public class A193998 extends Transpose {

  /** Construct the sequence. */
  public A193998() {
    super(new A193997());
  }
}
