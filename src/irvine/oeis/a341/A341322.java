package irvine.oeis.a341;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A341322 Primes p such that (p*r) == q (mod p+r) where q and r are the next primes after p.
 * @author Georg Fischer
 */
public class A341322 extends FilterSequence {

  /** Construct the sequence. */
  public A341322() {
    super(1, new A000040(), p -> {
      final Z q = Functions.NEXT_PRIME.z(p);
      final Z r = Functions.NEXT_PRIME.z(q);
      return p.multiply(r).mod(p.add(r)).equals(q);
    });
  }
}
