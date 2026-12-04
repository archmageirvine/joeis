package irvine.oeis.a392;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A392879 Let p = A129252(n), if p = 1, then a(n) = n, otherwise a(n) = n * p^((e mod p)-e) * q^floor(e/p), where e is p-adic valuation of n and q is the least prime number greater than p.
 * @author Gregory Morse
 */
public class A392879 extends LambdaSequence {

  /** Construct the sequence. */
  public A392879() {
    super(1, A392879::carry);
  }

  private static Z carry(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      if (p.compareTo(Z.valueOf(e)) <= 0) {
        final long q = e / p.longValueExact();
        return Z.valueOf(n).divide(p.pow(q * p.longValueExact())).multiply(Functions.NEXT_PRIME.z(p).pow(q));
      }
    }
    return Z.valueOf(n);
  }
}
