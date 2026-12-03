package irvine.oeis.a286;

import irvine.oeis.LambdaSequence;

/**
 * A286786 Column 1 of A286781.
 * @author Gregory Morse
 */
public class A286786 extends LambdaSequence {

  /** Construct the sequence. */
  public A286786() {
    super(1, new LoopDiagramSeries(LoopDiagramSeries.Equation.SELF_ENERGY, 1, false).column(1));
  }
}
