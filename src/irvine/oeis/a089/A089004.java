package irvine.oeis.a089;

import irvine.oeis.gf.EgfSequence;

/**
 * A089004 Number of partitions of an n-element set that have at least one odd block.
 *
 * E.g.f.: exp(cosh(x)-1)*(exp(sinh(x))-1)
 * @author Georg Fischer
 */
public class A089004 extends EgfSequence {

  /** Construct the sequence. */
  public A089004() {
    super(1, "exp((cosh(x)-1))*(exp(sinh(x))-1)");
  }
}
