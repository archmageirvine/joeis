package irvine.oeis.a210;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A210757 Primes less than 100 sorted lexicographically in decimal representation.
 * @author Georg Fischer, Gregory Morse
 */
public class A210757 extends FiniteSequence {

  /** Construct the sequence. */
  public A210757() {
    super(1, FINITE, new Z[0]);
    final A210759 primes = new A210759(100);
    Z p;
    while ((p = primes.next()) != null) {
      add(p);
    }
  }
}
