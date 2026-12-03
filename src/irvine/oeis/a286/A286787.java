package irvine.oeis.a286;

import irvine.oeis.LambdaSequence;

/**
 * A286787 Column 2 of A286781.
 * @author Gregory Morse
 */
public class A286787 extends LambdaSequence {

  /** Construct the sequence. */
  public A286787() {
    super(2, new LoopDiagramSeries(LoopDiagramSeries.Equation.SELF_ENERGY, 2, false).column(2));
  }
}
