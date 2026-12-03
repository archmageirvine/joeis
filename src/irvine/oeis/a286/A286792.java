package irvine.oeis.a286;

import irvine.oeis.LambdaSequence;

/**
 * A286792 Column 7 of A286781.
 * @author Gregory Morse
 */
public class A286792 extends LambdaSequence {

  /** Construct the sequence. */
  public A286792() {
    super(7, new LoopDiagramSeries(LoopDiagramSeries.Equation.SELF_ENERGY, 7, false).column(7));
  }
}
