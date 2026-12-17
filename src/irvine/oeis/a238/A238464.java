package irvine.oeis.a238;

import irvine.oeis.gf.EgfSequence;

/**
 * A238464 Generalized ordered Bell numbers Bo(7,n).
 * @author Georg Fischer
 */
public class A238464 extends EgfSequence {

  /** Construct the sequence. */
  public A238464() {
    super(0, "1/(8-7*exp(x))");
  }
}
