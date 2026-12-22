package irvine.oeis.a139;

import irvine.oeis.gf.EgfSequence;

/**
 * A139134 a(n) = n-th derivative of Sec(Exp(z)-1) at z=0.
 * @author Gregory Morse
 */
public class A139134 extends EgfSequence {

  /** Construct the sequence. */
  public A139134() {
    super(0, "sec((exp(x) - 1))");
  }
}
