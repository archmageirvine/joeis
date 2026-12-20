package irvine.oeis.a004;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.gf.EgfSequence;

/**
 * A004121 Generalized weak orders on n points.
 * @author Sean A. Irvine
 */
public class A004121 extends EgfSequence {

  /** Construct the sequence. */
  public A004121() {
    super(1, SQ.divide(SQ.one(), SQ.subtract(SQ.add(SQ.one(), SQ.one()), Series.createEgf(new LambdaSequence(0, n -> Z.ONE.shiftLeft(n * (n + 1L) / 2))))));
  }
}
