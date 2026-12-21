package irvine.oeis.a239;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A239548 Primes p such that gcd(Lucas(p), Mersenne(p)) &gt; 1.
 * @author Gregory Morse
 */
public class A239548 extends FilterSequence {

  /** Construct the sequence. */
  public A239548() {
    super(1, new LambdaSequence(2, Z::valueOf), n ->
      n.isProbablePrime() && (Functions.GCD.z(Functions.FIBONACCI.z(n.subtract(1))
        .add(Functions.FIBONACCI.z(n.add(1))), Z.valueOf(2).pow(n).subtract(1))
        .compareTo(Z.valueOf(1)) > 0));
  }
}
