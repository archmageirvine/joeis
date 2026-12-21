package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.cons.DecimalExpansionFromContinuedFractionSequence;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A308744 Decimal expansion of BesselI(4/5,2/5)/BesselI(-1/5,2/5).
 * @author Gregory Morse
 */
public class A308744 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A308744() {
    super(0, new DecimalExpansionFromContinuedFractionSequence(0, new LambdaSequence(0, n -> Z.valueOf(5 * n + 4))).getCR().inverse());
  }
}
