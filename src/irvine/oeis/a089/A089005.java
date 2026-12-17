package irvine.oeis.a089;

import irvine.oeis.gf.EgfSequence;

/**
 * A089005 Number of partitions of n-set with at least one even block.
 *
 * E.g.f.: exp(sinh(x))*(exp(cosh(x)-1)-1)
 * @author Georg Fischer
 */
public class A089005 extends EgfSequence {

  /** Construct the sequence. */
  public A089005() {
    super(1, "exp(sinh(x))*(exp((cosh(x)-1))-1)");
  }
}
