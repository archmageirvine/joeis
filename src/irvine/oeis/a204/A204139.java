package irvine.oeis.a204;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a162.A162859;

/**
 * A204139 Primes p such that 9p^2 is a penholodigital square (A036744).
 * @author Georg Fischer
 */
public class A204139 extends FiniteSequence {

  /** Construct the sequence. */
  public A204139() {
    super(1, FINITE, new Z[0]);
    final A162859 seq = new A162859();
    for (Z n; (n = seq.next()) != null; ) {
      if (n.isProbablePrime()) {
        add(n);
      }
    }
  }
}
