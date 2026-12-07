package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A286797 Row sums of A286796.
 * @author Gregory Morse
 */
public class A286797 extends Sequence0 {

  private final LoopDiagramSeries mSeries = new LoopDiagramSeries(LoopDiagramSeries.Equation.SKELETON_VERTEX, 0, true);
  private int mN = -1;

  @Override
  public Z next() {
    return mSeries.derivedCoefficient(++mN, 0);
  }
}
