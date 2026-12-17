package irvine.oeis.a265;

import irvine.oeis.gf.EgfSequence;

/**
 * A265325 Number of n-digit decimal numbers with leading zeros allowed where no digit appears exactly twice.
 *
 * E.g.f.: (exp(x)-x^2/2)^10
 * @author Georg Fischer
 */
public class A265325 extends EgfSequence {

  /** Construct the sequence. */
  public A265325() {
    super(1, "(exp(x)-((x^2)/2))^10");
  }
}
