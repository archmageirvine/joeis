package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A176117 Primes p such that T(p) is prime in Juricevic conjecture on classification of Lehmer triples.
 * @author Georg Fischer
 */
public class A176117 extends FilterSequence {

  /** Construct the sequence. */
  public A176117() {
    // The conjugate powers in T(p) combine to give twice L(4p+1).
    super(1, new A000040(), p -> Functions.LUCAS.z(p.multiply(4).add(1))
      .multiply2().add(3).divide(5).bigIntegerValue().isProbablePrime(80));
  }
}
