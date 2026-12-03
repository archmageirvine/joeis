package irvine.oeis.a283;

import irvine.factor.util.PrimorialFactors;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A283478 a(n) = A097248(A108951(n)).
 * @author Gregory Morse
 */
public class A283478 extends LambdaSequence {

  /** Construct the sequence. */
  public A283478() {
    super(1, n -> PrimorialFactors.carryInflation(Z.valueOf(n)));
  }
}
