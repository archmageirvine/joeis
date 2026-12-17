package irvine.oeis.a144;

import irvine.oeis.gf.EgfSequence;

/**
 * A144263 Number of ways of placing n labeled balls into n unlabeled (but7-colored) boxes.
 * @author Georg Fischer
 */
public class A144263 extends EgfSequence {

  /** Construct the sequence. */
  public A144263() {
    super(0, "exp(7*(exp(x)-1))");
  }
}
