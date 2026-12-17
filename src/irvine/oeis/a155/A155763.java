package irvine.oeis.a155;

import irvine.factor.prime.PrimeCountSieve;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a052.A052015;

/**
 * A155763 Indices of primes with digits in strictly increasing order.
 * @author Georg Fischer, Gregory Morse
 */
public class A155763 extends FiniteSequence {

  /** Construct the sequence. */
  public A155763() {
    super(1, FINITE, new Z[0]);
    final A052015 seq = new A052015();
    for (Z p; (p = seq.next()) != null; ) {
      add(Z.valueOf(PrimeCountSieve.count(p.longValueExact())));
    }
  }
}
