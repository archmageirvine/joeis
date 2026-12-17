package irvine.oeis.a216;

import irvine.oeis.gf.EgfSequence;

/**
 * A216401 E.g.f.: artanh(x*exp(x)).
 *
 * E.g.f.: arctanh(x*exp(x))
 * @author Georg Fischer
 */
public class A216401 extends EgfSequence {

  /** Construct the sequence. */
  public A216401() {
    super(1, "atanh((x*exp(x)))");
  }
}
