package irvine.oeis.a024;

import irvine.math.q.Q;
import irvine.oeis.a009.A009752;
import irvine.oeis.gf.EgfSequence;

/**
 * A024255 a(0)=0, a(n) = n*E(2n-1) for n &gt;= 1, where E(n) = A000111(n) are the Euler (or up-down) numbers.
 * @author Sean A. Irvine
 */
public class A024255 extends EgfSequence {

  /** Construct the sequence. */
  public A024255() {
    super(0, 2, SQ.multiply(new A009752().s(), Q.HALF));
  }
}
