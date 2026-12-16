package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193964 Mirror of the triangle A193963.
 * @author Gregory Morse
 */
public class A193964 extends Transpose {

  /** Construct the sequence. */
  public A193964() {
    super(new A193963());
  }
}
