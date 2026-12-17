package irvine.oeis.a330;

import irvine.oeis.gf.EgfProductSequence;

/**
 * A330517 Expansion of e.g.f. Product_{k&gt;=1} sech(x^k) (even powers only).
 * @author Gregory Morse
 */
public class A330517 extends EgfProductSequence {

  /** Construct the sequence. */
  public A330517() {
    super(2, "sech(x)");
  }
}
