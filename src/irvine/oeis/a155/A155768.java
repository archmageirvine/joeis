package irvine.oeis.a155;

import irvine.factor.prime.PrimeCountSieve;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a052.A052014;

/**
 * A155768 Indices of primes with digits in strictly decreasing order.
 * @author Georg Fischer, Gregory Morse
 */
public class A155768 extends FiniteSequence {

  /** Construct the sequence. */
  public A155768() {
    super(1, FINITE, new Z[0]);
    final A052014 seq = new A052014();
    for (Z p; (p = seq.next()) != null; ) {
      add(Z.valueOf(PrimeCountSieve.count(p.longValueExact())));
    }
  }
}
