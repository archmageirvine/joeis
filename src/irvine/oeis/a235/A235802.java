package irvine.oeis.a235;

import irvine.oeis.gf.EgfSequence;

/**
 * A235802 Expansion of e.g.f.: 1/(1 - x)^(2/(2-x)).
 *
 * E.g.f.: 1/(1 - x)^(2/(2-x))
 * @author Georg Fischer
 */
public class A235802 extends EgfSequence {

  /** Construct the sequence. */
  public A235802() {
    super(0, "1/exp((log((1-x))*(2/(2-x))))");
  }
}
