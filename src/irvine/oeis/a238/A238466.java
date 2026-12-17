package irvine.oeis.a238;

import irvine.oeis.gf.EgfSequence;

/**
 * A238466 Generalized ordered Bell numbers Bo(9,n).
 * @author Georg Fischer
 */
public class A238466 extends EgfSequence {

  /** Construct the sequence. */
  public A238466() {
    super(0, "1/(10-9*exp(x))");
  }
}
