package irvine.oeis.a286;

import irvine.oeis.LambdaSequence;

/**
 * A286789 Column 4 of A286781.
 * @author Gregory Morse
 */
public class A286789 extends LambdaSequence {

  /** Construct the sequence. */
  public A286789() {
    super(4, new LoopDiagramSeries(LoopDiagramSeries.Equation.SELF_ENERGY, 4, false).column(4));
  }
}
