package irvine.oeis.a096;

import irvine.math.z.Z;
import irvine.oeis.PhiSigmaFunctions;

/**
 * A096995 Number of transient terms if f(x) = sigma(phi(x)) = A062402 is iterated at initial value = 2^n.
 * @author Gregory Morse
 */
public class A096995 extends A096994 {

  @Override
  protected Z step(final Z x) {
    return PhiSigmaFunctions.sigmaPhi(x);
  }
}
