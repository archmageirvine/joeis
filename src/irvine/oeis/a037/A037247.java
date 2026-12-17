package irvine.oeis.a037;

import irvine.oeis.a000.A000055;
import irvine.oeis.gf.SeriesReversionSequence;

/**
 * A037247 Reversion of g.f. (beginning with x term) for number of trees with n nodes.
 * @author Sean A. Irvine
 */
public class A037247 extends SeriesReversionSequence {

  /** Construct the sequence. */
  public A037247() {
    super(0, new A000055().skip());
  }
}
