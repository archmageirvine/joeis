package irvine.oeis.a006;

import irvine.oeis.a000.A000594;
import irvine.oeis.gf.SeriesReversionSequence;

/**
 * A006147 Reversion of Ramanujan numbers.
 * @author Sean A. Irvine
 */
public class A006147 extends SeriesReversionSequence {

  /** Construct the sequence. */
  public A006147() {
    super(1, new A000594());
  }
}
