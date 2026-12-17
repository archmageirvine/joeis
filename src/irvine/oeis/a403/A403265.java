package irvine.oeis.a403;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a045.A045954;
import irvine.oeis.a402.A402424;

/**
 * A403265 allocated for Sebastian Welk.
 * @author Sean A. Irvine
 */
public class A403265 extends A402424 {

  /** Construct the sequence. */
  public A403265() {
    super(new DifferenceSequence(new A045954()));
  }
}
