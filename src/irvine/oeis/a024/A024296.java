package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009378;
import irvine.oeis.gf.EgfSequence;

/**
 * A024296 E.g.f.: log(1+tan(x)*sinh(x))/2 (even powers only).
 * @author Sean A. Irvine
 */
public class A024296 extends EgfSequence {

  /** Construct the sequence. */
  public A024296() {
    super(0, 2, SQ.multiply(new A009378().s(), Q.HALF));
  }
}
