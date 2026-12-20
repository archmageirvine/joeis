package irvine.oeis.a006;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;
import irvine.oeis.gf.EgfSequence;

/**
 * A006673 E.g.f. is the logarithmic derivative of e.g.f. for Pell numbers [1, 0, 1, 2, 5, ...].
 * @author Sean A. Irvine
 */
public class A006673 extends EgfSequence {

  private static Series<Q> gf() {
    // S = sinh(sqrt(2)*x)/sqrt(2), C = cosh(sqrt(2)*x).
    final Series<Q> s = Series.createEgf((Sequence) new LambdaSequence(0, n -> (n & 1) == 0 ? Z.ZERO : Z.ONE.shiftLeft(n / 2)));
    return SQ.divide(s, SQ.subtract(SQ.diff(s), s));
  }

  /** Construct the sequence. */
  public A006673() {
    super(0, gf());
  }
}
