package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368017 Expansion of e.g.f. exp(exp(x) - exp(3*x)).
 * @author Georg Fischer
 */
public class A368017 extends EgfSequence {

  /** Construct the sequence. */
  public A368017() {
    super(0, "exp((exp(x)-exp((3*x))))");
  }
}
