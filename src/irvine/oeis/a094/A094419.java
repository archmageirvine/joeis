package irvine.oeis.a094;

import irvine.oeis.gf.EgfSequence;

/**
 * A094419 Generalized ordered Bell numbers Bo(6,n).
 * @author Georg Fischer
 */
public class A094419 extends EgfSequence {

  /** Construct the sequence. */
  public A094419() {
    super(0, "1/(7-6*exp(x))");
  }
}
