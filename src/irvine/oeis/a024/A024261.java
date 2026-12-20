package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009377;
import irvine.oeis.gf.EgfSequence;

/**
 * A024261 Expansion of log(1+tan(x)*sin(x))/2.
 * @author Sean A. Irvine
 */
public class A024261 extends EgfSequence {

  /** Construct the sequence. */
  public A024261() {
    super(0, 2, SQ.multiply(new A009377().s(), Q.HALF));
  }
}
