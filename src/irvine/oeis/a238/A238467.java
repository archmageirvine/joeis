package irvine.oeis.a238;

import irvine.oeis.gf.EgfSequence;

/**
 * A238467 Generalized ordered Bell numbers Bo(10,n).
 * @author Georg Fischer
 */
public class A238467 extends EgfSequence {

  /** Construct the sequence. */
  public A238467() {
    super(0, "1/(11-10*exp(x))");
  }
}
