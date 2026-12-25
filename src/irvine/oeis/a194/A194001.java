package irvine.oeis.a194;

import irvine.oeis.triangle.Transpose;

/**
 * A194001 Mirror of the triangle A194000.
 * @author Gregory Morse
 */
public class A194001 extends Transpose {

  /** Construct the sequence. */
  public A194001() {
    super(new A194000());
  }
}
