package irvine.oeis.a094;

import irvine.oeis.gf.EgfSequence;

/**
 * A094417 Generalized ordered Bell numbers Bo(4,n).
 * @author Georg Fischer
 */
public class A094417 extends EgfSequence {

  /** Construct the sequence. */
  public A094417() {
    super(0, "1/(5-4*exp(x))");
  }
}
