package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A176180 Primes p such that gcd(p(n)-1, p(n+1)-1) != gcd(p(n)+1, p(n+1)+1).
 * @author Gregory Morse
 */
public class A176180 extends FilterSequence {

  /** Construct the sequence. */
  public A176180() {
    super(1, new A000040(), p -> {
      final Z q = Functions.NEXT_PRIME.z(p);
      return !p.subtract(1).gcd(q.subtract(1)).equals(p.add(1).gcd(q.add(1)));
    });
  }
}
