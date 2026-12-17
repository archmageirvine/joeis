package irvine.oeis.a094;

import irvine.oeis.gf.EgfSequence;

/**
 * A094418 Generalized ordered Bell numbers Bo(5,n).
 * @author Georg Fischer
 */
public class A094418 extends EgfSequence {

  /** Construct the sequence. */
  public A094418() {
    super(0, "1/(6-5*exp(x))");
  }
}
