package irvine.oeis.a175;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001597;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A175064 a(1) = 1; for n &gt;= 2, a(n) = number of ways h to write the n-th perfect power A001597(n) as m^k with m &gt;= 2 and k &gt;= 1.
 * @author Gregory Morse
 */
public class A175064 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A175064() {
    super(new A001597(), A175064::representations);
  }

  private static Z representations(final Z n) {
    if (Z.ONE.equals(n)) {
      return Z.ONE;
    }
    final FactorSequence fs = Jaguar.factor(n);
    int g = 0;
    for (final Z p : fs.toZArray()) {
      g = Functions.GCD.i(g, fs.getExponent(p));
    }
    return Functions.SIGMA0.z(g);
  }
}
