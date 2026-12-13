package irvine.oeis.a392;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.a124.A124010;

/**
 * A392066 Irregular triangle read by rows: row n lists the primes with exponent &gt; 1 in the prime factorization of n. If no such primes exist, row n = {0}.
 * @author Gregory Morse
 */
public class A392066 extends A124010 {

  /** Construct the sequence. */
  public A392066() {
    super(1);
  }

  @Override
  protected Z[] row(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    return Arrays.stream(fs.toZArray()).filter(p -> fs.getExponent(p) > 1).toArray(Z[]::new);
  }
}
