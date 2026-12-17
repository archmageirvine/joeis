package irvine.oeis.a280;

import irvine.oeis.gf.EgfSequence;

/**
 * A280939 Expansion of e.g.f.: 2*sinh(x/2) / sqrt(2 - exp(x)).
 *
 * E.g.f.: 2*sinh(x/2) / sqrt(2 - exp(x))
 * @author Georg Fischer
 */
public class A280939 extends EgfSequence {

  /** Construct the sequence. */
  public A280939() {
    super(1, "(2*sinh((x/2)))/sqrt((2-exp(x)))");
  }
}
