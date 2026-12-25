package irvine.oeis.a194;

import irvine.oeis.triangle.Transpose;

/**
 * A194008 Mirror of the triangle A194007.
 * @author Gregory Morse
 */
public class A194008 extends Transpose {

  /** Construct the sequence. */
  public A194008() {
    super(new A194007());
  }
}
