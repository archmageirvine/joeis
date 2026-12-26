package irvine.oeis.a100;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A100450 Number of ordered triples (i,j,k) with |i| + |j| + |k| &lt;= n and gcd(i,j,k) &lt;= 1.
 * @author Sean A. Irvine
 */
public class A100450 extends GfSequence {

  /** Construct the sequence. */
  public A100450() {
    super(0, SQ.divide(SQ.add(SQ.one(), Series.createSum("mu(k)*((1+x^k)/(1-x^k))^3", 1)), SQ.oneMinusXToTheN(1)));
  }
}
