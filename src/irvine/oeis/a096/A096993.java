package irvine.oeis.a096;

import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.PhiSigmaFunctions;

/**
 * A096993 Function A062402(x) = sigma(phi(x)) is iterated with initial value=n. a(n) is the length of cycle into which the trajectory merges.
 * @author Gregory Morse
 */
public class A096993 extends A096859 {

  @Override
  protected Z step(final Z x) {
    return PhiSigmaFunctions.sigmaPhi(x);
  }

  @Override
  protected Z statistic(final Set<Z> values, final int tail) {
    return Z.valueOf(values.size() - tail);
  }
}
