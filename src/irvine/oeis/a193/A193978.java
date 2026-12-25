package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193978 Mirror of the triangle A193977.
 * @author Gregory Morse
 */
public class A193978 extends Transpose {

  /** Construct the sequence. */
  public A193978() {
    super(new A193977());
  }
}
