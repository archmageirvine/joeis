package irvine.oeis.a238;

import irvine.oeis.gf.EgfSequence;

/**
 * A238465 Generalized ordered Bell numbers Bo(8,n).
 * @author Georg Fischer
 */
public class A238465 extends EgfSequence {

  /** Construct the sequence. */
  public A238465() {
    super(0, "1/(9-8*exp(x))");
  }
}
