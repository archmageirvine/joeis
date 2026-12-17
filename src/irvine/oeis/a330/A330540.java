package irvine.oeis.a330;

import irvine.oeis.gf.EgfProductSequence;

/**
 * A330540 Expansion of e.g.f. Product_{k&gt;=1} (1 + arcsinh(x^k)).
 * @author Gregory Morse
 */
public class A330540 extends EgfProductSequence {

  /** Construct the sequence. */
  public A330540() {
    super(1, "(1+asinh(x))");
  }
}
