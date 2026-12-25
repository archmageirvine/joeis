package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193847 Mirror of the triangle A193846.
 * @author Gregory Morse
 */
public class A193847 extends Transpose {

  /** Construct the sequence. */
  public A193847() {
    super(new A193846());
  }
}
