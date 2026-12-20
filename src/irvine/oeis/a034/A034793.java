package irvine.oeis.a034;

import irvine.math.z.ZUtils;
import irvine.oeis.GreedyPairSequence;
import irvine.oeis.a000.A000027;

/**
 * A034793 a(1)=1; thereafter a(n+1) is the least k &gt; a(n) such that k is a square mod a(i) for all i &lt;= n.
 * @author Sean A. Irvine
 */
public class A034793 extends GreedyPairSequence {

  /** Construct the sequence. */
  public A034793() {
    super(1, new A000027(), (n, t) -> ZUtils.isQuadraticResidue(n, t));
  }
}
