package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.cons.DecimalExpansionFromContinuedFractionSequence;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A308739 Decimal expansion of BesselI(1/3,2/3)/BesselI(-2/3,2/3).
 * @author Gregory Morse
 */
public class A308739 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A308739() {
    super(0, new DecimalExpansionFromContinuedFractionSequence(0, new LambdaSequence(0, n -> Z.valueOf(3 * n + 1))).getCR().inverse());
  }
}
