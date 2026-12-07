package irvine.oeis.a286;

import irvine.oeis.LambdaSequence;

/**
 * A286791 Column 6 of A286781.
 * @author Gregory Morse
 */
public class A286791 extends LambdaSequence {

  /** Construct the sequence. */
  public A286791() {
    super(6, new LoopDiagramSeries(LoopDiagramSeries.Equation.SELF_ENERGY, 6, false).column(6));
  }
}
