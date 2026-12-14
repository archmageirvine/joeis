package irvine.oeis.a402;

import irvine.oeis.a403.A403130;
import irvine.oeis.cons.ContinuedFractionSequence;

/**
 * A402755 allocated for Daniel Hoyt.
 * @author Sean A. Irvine
 */
public class A402755 extends ContinuedFractionSequence {

  /** Construct the sequence. */
  public A402755() {
    super(0, new A403130());
  }
}
