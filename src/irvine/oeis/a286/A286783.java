package irvine.oeis.a286;

import java.util.function.Function;

import irvine.math.z.Z;

/**
 * A286783 Triangle T(n,k) read by rows: coefficients of polynomials P_n(t) defined in Formula section.
 * @author Gregory Morse
 */
public class A286783 extends DiagramTriangle {

  /** Construct the sequence. */
  public A286783() {
    super(n -> Math.max(n, 1), new LoopDiagramSeries(LoopDiagramSeries.Equation.SELF_ENERGY, Integer.MAX_VALUE, false)::derivedCoefficient);
  }

  /**
   * Select the given column without computing higher powers of the loop weight.
   * @param k column
   * @return the indexed column
   */
  public static Function<Long, Z> column(final int k) {
    return new LoopDiagramSeries(LoopDiagramSeries.Equation.SELF_ENERGY, k, false).derivedColumn(k);
  }
}
