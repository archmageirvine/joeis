package irvine.oeis.a372;

import irvine.oeis.gf.EgfSequence;

/**
 * A372508 Expansion of e.g.f. exp(sinh(x)) - exp(cosh(x) - 1).
 * @author Georg Fischer
 */
public class A372508 extends EgfSequence {

  /** Construct the sequence. */
  public A372508() {
    super(0, "exp(sinh(x))-exp((cosh(x)-1))");
  }
}
