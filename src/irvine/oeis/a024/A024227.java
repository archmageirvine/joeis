package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009626;
import irvine.oeis.gf.EgfSequence;

/**
 * A024227 Expansion of sinh(x)*sin(sin(x))/2.
 * @author Sean A. Irvine
 */
public class A024227 extends EgfSequence {

  /** Construct the sequence. */
  public A024227() {
    super(0, 2, SQ.multiply(new A009626().s(), Q.HALF));
  }
}
