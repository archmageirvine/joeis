package irvine.oeis.a304;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A304038 Irregular triangle T(n,k) read by rows: first row is 0, n-th row (n &gt; 1) lists indices of distinct primes dividing n.
 * @author Gregory Morse
 */
public class A304038 extends DivisorRows {

  /** Construct the sequence. */
  public A304038() {
    super(1, 1, n -> n == 1 ? new Z[] {Z.ZERO}
      : Arrays.stream(Jaguar.factor(n).toZArray()).sorted().map(Functions.PRIME_PI::z).toArray(Z[]::new));
  }
}
