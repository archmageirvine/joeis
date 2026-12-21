package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.cons.DecimalExpansionFromContinuedFractionSequence;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A308742 Decimal expansion of BesselI(3/4,1/2)/BesselI(-1/4,1/2).
 * @author Gregory Morse
 */
public class A308742 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A308742() {
    super(0, new DecimalExpansionFromContinuedFractionSequence(0, new LambdaSequence(0, n -> Z.valueOf(4 * n + 3))).getCR().inverse());
  }
}
