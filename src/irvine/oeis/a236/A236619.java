package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AdditiveSplitSequence;

/**
 * A236619 a(n) = |{0 &lt; k &lt; n: prime(m)^3 + 2*m^3 and m^3 + 2*prime(m)^3 are both prime with m = 3*phi(k) + phi(n-k) - 1}|, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A236619 extends AdditiveSplitSequence {

  /** Construct the sequence. */
  public A236619() {
    super(Functions.PHI::l, Functions.PHI::l, n -> n - 1, (a, b) -> 3 * a + b - 1,
      m -> {
        final Z p = Functions.PRIME.z(m).pow(3);
        final Z q = Z.valueOf(m).pow(3);
        return p.add(q.multiply2()).isProbablePrime() && q.add(p.multiply2()).isProbablePrime();
      }, true);
  }
}
