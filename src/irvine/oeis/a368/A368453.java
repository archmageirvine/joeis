package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368453 Expansion of e.g.f. 3*exp(x) / (4 - exp(3*x)).
 * @author Georg Fischer
 */
public class A368453 extends EgfSequence {

  /** Construct the sequence. */
  public A368453() {
    super(0, "((3*x^0)*exp(x))/((4*x^0)-exp((3*x)))");
  }
}
