package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193970 Mirror of the triangle A193969.
 * @author Gregory Morse
 */
public class A193970 extends Transpose {

  /** Construct the sequence. */
  public A193970() {
    super(new A193969());
  }
}
