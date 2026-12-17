package irvine.oeis.a084;

import irvine.oeis.gf.EgfSequence;

/**
 * A084098 Expansion of e.g.f. exp(x)*tan(2*x)/2.
 *
 * E.g.f.: exp(x)*tan(2*x)/2
 * @author Georg Fischer
 */
public class A084098 extends EgfSequence {

  /** Construct the sequence. */
  public A084098() {
    super(0, "(exp(x)*tan((2*x)))/2");
  }
}
