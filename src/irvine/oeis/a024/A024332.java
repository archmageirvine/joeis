package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009458;
import irvine.oeis.gf.EgfSequence;

/**
 * A024332 E.g.f.: sin(log(1+x))*log(1+x)/2.
 * @author Sean A. Irvine
 */
public class A024332 extends EgfSequence {

  /** Construct the sequence. */
  public A024332() {
    super(0, SQ.multiply(new A009458().s(), Q.HALF));
  }
}
