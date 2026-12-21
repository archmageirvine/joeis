package irvine.oeis.a187;

import irvine.oeis.a026.A026465;
import irvine.oeis.cons.DecimalExpansionFromContinuedFractionSequence;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A187061 Digits of the decimal expansion the constant whose continued fraction expansion is given by (a suffix of) A026465 (just start from the second term): [0;2,1,1,2,2,2,1,1,2,1,1,...]=0.3867499707....
 * @author Gregory Morse
 */
public class A187061 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A187061() {
    super(0, new DecimalExpansionFromContinuedFractionSequence(0, new A026465().skip(1)).getCR().inverse());
  }
}
