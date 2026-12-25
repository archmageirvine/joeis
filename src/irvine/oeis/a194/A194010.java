package irvine.oeis.a194;

import irvine.oeis.triangle.Transpose;

/**
 * A194010 Mirror of the triangle A194009.
 * @author Gregory Morse
 */
public class A194010 extends Transpose {

  /** Construct the sequence. */
  public A194010() {
    super(new A194009());
  }
}
