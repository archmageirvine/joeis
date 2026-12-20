package irvine.oeis.a034;

import irvine.math.z.ZUtils;
import irvine.oeis.GreedyPairSequence;
import irvine.oeis.a000.A000037;

/**
 * A034901 a(n) is square mod a(i), i &lt; n; a(n) nonsquare; a(1) = 2.
 * @author Sean A. Irvine
 */
public class A034901 extends GreedyPairSequence {

  /** Construct the sequence. */
  public A034901() {
    super(1, new A000037(), (n, t) -> ZUtils.isQuadraticResidue(n, t));
  }
}
