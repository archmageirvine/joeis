package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009422;
import irvine.oeis.gf.EgfSequence;

/**
 * A024338 Expansion of log(1+x)*log(1+tan(x))/2.
 * @author Sean A. Irvine
 */
public class A024338 extends EgfSequence {

  /** Construct the sequence. */
  public A024338() {
    super(0, SQ.multiply(new A009422().s(), Q.HALF));
  }
}
