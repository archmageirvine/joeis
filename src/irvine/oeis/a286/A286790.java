package irvine.oeis.a286;

import irvine.oeis.LambdaSequence;

/**
 * A286790 Column 5 of A286781.
 * @author Gregory Morse
 */
public class A286790 extends LambdaSequence {

  /** Construct the sequence. */
  public A286790() {
    super(5, new LoopDiagramSeries(LoopDiagramSeries.Equation.SELF_ENERGY, 5, false).column(5));
  }
}
