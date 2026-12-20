package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009789;
import irvine.oeis.gf.EgfSequence;

/**
 * A024333 Expansion of e.g.f: tanh(log(1+x)^2)/2.
 * @author Sean A. Irvine
 */
public class A024333 extends EgfSequence {

  /** Construct the sequence. */
  public A024333() {
    super(0, SQ.multiply(new A009789().s(), Q.HALF));
  }
}
