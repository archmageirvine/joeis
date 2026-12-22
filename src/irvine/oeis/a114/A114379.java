package irvine.oeis.a114;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a077.A077800;

/**
 * A114379 Sums of p-th to the q-th prime where p and q are twin primes.
 * @author Gregory Morse
 */
public class A114379 extends LambdaSequence {

  /** Construct the sequence. */
  public A114379() {
    this(DirectSequence.forceCreate(1, new A077800()));
  }

  private A114379(final DirectSequence a077800) {
    super(1, n ->
      Integers.SINGLETON.sum(a077800.a(Z.TWO.multiply(n).subtract(1)).longValueExact(), a077800.a(Z.TWO
        .multiply(n)).longValueExact(), k -> Functions.PRIME.z(k)));
  }
}
