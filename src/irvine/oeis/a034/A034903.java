package irvine.oeis.a034;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.GreedyPairSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000037;

/**
 * A034903 a(i) is a square mod a(j), i &lt;&gt; j.
 * @author Sean A. Irvine
 */
public class A034903 extends GreedyPairSequence {

  /** Construct the sequence. */
  public A034903() {
    super(1, new PrependSequence(new A000037(), Z.ONE), (n, t) -> ZUtils.isQuadraticResidue(n, t) && ZUtils.isQuadraticResidue(t, n));
  }
}
