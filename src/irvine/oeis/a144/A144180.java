package irvine.oeis.a144;

import irvine.oeis.gf.EgfSequence;

/**
 * A144180 Number of ways of placing n labeled balls into n unlabeled (but 5-colored) boxes.
 * @author Georg Fischer
 */
public class A144180 extends EgfSequence {

  /** Construct the sequence. */
  public A144180() {
    super(0, "exp(5*(exp(x)-1))");
  }
}
