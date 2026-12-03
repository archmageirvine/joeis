package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A286794 Row sums of A286781.
 * @author Gregory Morse
 */
public class A286794 extends Sequence0 {

  private final LoopDiagramSeries mSeries = new LoopDiagramSeries(LoopDiagramSeries.Equation.SELF_ENERGY, 0, true);
  private int mN = -1;

  @Override
  public Z next() {
    return mSeries.coefficient(++mN, 0);
  }
}
