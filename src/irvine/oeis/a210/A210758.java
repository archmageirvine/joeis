package irvine.oeis.a210;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A210758 Primes less than 1000 sorted lexicographically in decimal representation.
 * @author Georg Fischer, Gregory Morse
 */
public class A210758 extends FiniteSequence {

  /** Construct the sequence. */
  public A210758() {
    super(1, FINITE, new Z[0]);
    final A210759 primes = new A210759(1000);
    Z p;
    while ((p = primes.next()) != null) {
      add(p);
    }
  }
}
