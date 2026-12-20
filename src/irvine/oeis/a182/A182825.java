package irvine.oeis.a182;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;
import irvine.oeis.gf.EgfSequence;

/**
 * A182825 E.g.f. 1/(cos(sqrt(3)*x) - sin(sqrt(3)*x)/sqrt(3)).
 * @author Georg Fischer
 * @author Sean A. Irvine
 */
public class A182825 extends EgfSequence {

  /** Construct the sequence. */
  public A182825() {
    super(0, SQ.divide(SQ.one(), Series.createEgf((Sequence) new LambdaSequence(0, n -> Z.valueOf(-3).pow(n / 2).multiply((n & 1) == 0 ? 1 : -1)))));
  }
}
