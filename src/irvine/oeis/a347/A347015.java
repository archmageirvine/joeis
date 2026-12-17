package irvine.oeis.a347;

import irvine.oeis.gf.EgfSequence;

/**
 * A347015 Expansion of e.g.f. 1 / (1 + 3 * log(1 - x))^(1/3).
 *
 * E.g.f.: 1 / (1 + 3 * log(1 - x))^(1/3)
 * @author Georg Fischer
 */
public class A347015 extends EgfSequence {

  /** Construct the sequence. */
  public A347015() {
    super(0, "1/exp((log((1+(3*log((1-x)))))*(1/3)))");
  }
}
