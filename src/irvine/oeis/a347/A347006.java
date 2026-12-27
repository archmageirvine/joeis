package irvine.oeis.a347;

import irvine.oeis.gf.MinimumLetterMultiplicity;

/**
 * A347006 E.g.f.: Product_{k&gt;=1} (1 + exp(x) * x^k / k!).
 * @author Gregory Morse
 */
public class A347006 extends MinimumLetterMultiplicity {

  /** Construct the sequence. */
  public A347006() {
    super(Mode.SELECT);
  }
}
