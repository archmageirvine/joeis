package irvine.oeis.a171;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a087.A087097;

/**
 * A171121 The 81 three-digit lunar primes.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A171121 extends FiniteSequence {

  /** Construct the sequence. */
  public A171121() {
    super(1, FINITE, new Z[0]);
    final A087097 primes = new A087097();
    Z p;
    while ((p = primes.next()).compareTo(1000) < 0) {
      if (p.compareTo(100) >= 0) {
        add(p);
      }
    }
  }
}
