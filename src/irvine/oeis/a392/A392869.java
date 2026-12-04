package irvine.oeis.a392;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.PrimorialDigitArithmetic;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A392869 Numbers k for which A003415(k) &gt;= A276085(k),  where A003415 is the arithmetic derivative and A276085 is the primorial base log-function.
 * @author Gregory Morse
 */
public class A392869 extends FilterSequence {

  /** Construct the sequence. */
  public A392869() {
    super(1, new A000027(), A392869::accept);
  }

  private static boolean accept(final Z n) {
    final FactorSequence factors = Jaguar.factor(n);
    return PrimorialDigitArithmetic.logAtMost(factors, factors.arithmeticDerivative());
  }
}
