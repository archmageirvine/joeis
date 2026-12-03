package irvine.oeis.a286;

import irvine.oeis.LambdaSequence;

/**
 * A286793 Column 8 of A286781.
 * @author Gregory Morse
 */
public class A286793 extends LambdaSequence {

  /** Construct the sequence. */
  public A286793() {
    super(8, new LoopDiagramSeries(LoopDiagramSeries.Equation.SELF_ENERGY, 8, false).column(8));
  }
}
