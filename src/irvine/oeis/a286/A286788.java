package irvine.oeis.a286;

import irvine.oeis.LambdaSequence;

/**
 * A286788 Column 3 of A286781.
 * @author Gregory Morse
 */
public class A286788 extends LambdaSequence {

  /** Construct the sequence. */
  public A286788() {
    super(3, new LoopDiagramSeries(LoopDiagramSeries.Equation.SELF_ENERGY, 3, false).column(3));
  }
}
