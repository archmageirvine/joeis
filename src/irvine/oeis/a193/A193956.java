package irvine.oeis.a193;

import irvine.oeis.triangle.Transpose;

/**
 * A193956 Mirror of the triangle A193955.
 * @author Gregory Morse
 */
public class A193956 extends Transpose {

  /** Construct the sequence. */
  public A193956() {
    super(new A193955());
  }
}
