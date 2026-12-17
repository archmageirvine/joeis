package irvine.oeis.a375;

import irvine.oeis.gf.EgfSequence;

/**
 * A375176 Expansion of e.g.f. exp( (exp( (exp(9*x) - 1)/3 ) - 1)/3 ).
 * @author Georg Fischer
 */
public class A375176 extends EgfSequence {

  /** Construct the sequence. */
  public A375176() {
    super(0, "exp((exp((exp(9*x)-1)/3)-1)/3)");
  }
}
