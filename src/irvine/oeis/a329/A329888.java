package irvine.oeis.a329;

import irvine.factor.util.PrimorialFactors;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A329888 a(n) = A329900(A329602(n)); Heinz number of the even bisection (even-indexed parts) of the integer partition with Heinz number n.
 * partition with Heinz number n.
 * @author Gregory Morse
 */
public class A329888 extends LambdaSequence {

  /** Construct the sequence. */
  public A329888() {
    super(1, n -> PrimorialFactors.evenParts(Z.valueOf(n)));
  }
}
