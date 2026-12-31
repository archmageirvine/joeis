package irvine.oeis.a402;

import irvine.oeis.Combiner;
import irvine.oeis.a024.A024816;

/**
 * A402700 allocated for Wesley Ivan Hurt.
 * @author Sean A. Irvine
 */
public class A402700 extends Combiner {

  /** Construct the sequence. */
  public A402700() {
    super(1, new A024816(), new A402741(), SUBTRACT);
  }
}
