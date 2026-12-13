package irvine.oeis.a143;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a124.A124010;

/**
 * A143078 Triangle read by rows: row n (n &gt;= 2) has length pi(n) (see A000720) and the k-th term gives the exponent of prime(k) in the prime factorization of n.
 * @author Gregory Morse
 */
public class A143078 extends A124010 {

  /** Construct the sequence. */
  public A143078() {
    super(2);
  }

  @Override
  protected Z[] row(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] row = new Z[Functions.PRIME_PI.i(n)];
    Arrays.fill(row, Z.ZERO);
    for (final Z p : fs.toZArray()) {
      row[Functions.PRIME_PI.i(p) - 1] = Z.valueOf(fs.getExponent(p));
    }
    return row;
  }
}
