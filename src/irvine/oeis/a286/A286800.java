package irvine.oeis.a286;

import java.util.function.Function;

import irvine.math.z.Z;

/**
 * A286800 Triangle T(n,k) read by rows: coefficients of polynomials P_n(t) defined in Formula section.
 * @author Gregory Morse
 */
public class A286800 extends DiagramTriangle {

  /** Construct the sequence. */
  public A286800() {
    super(1, 1, n -> (int) ((2L * n + 2) / 3),
      new LoopDiagramSeries(LoopDiagramSeries.Equation.QUENCHED_VERTEX, Integer.MAX_VALUE, false)::coefficient);
  }

  /**
   * Evaluate the diagram polynomials at loop weight one.
   * @return the indexed row sums
   */
  public static Function<Long, Z> rowSums() {
    return new LoopDiagramSeries(LoopDiagramSeries.Equation.QUENCHED_VERTEX, 0, true).column(0);
  }
}
