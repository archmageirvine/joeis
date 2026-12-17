package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a119.A119461;

/**
 * A118703 Zero-free primes with digit sum equal to 7.
 * @author Georg Fischer, Gregory Morse
 */
public class A118703 extends FiniteSequence {

  /** Construct the sequence. */
  public A118703() {
    super(1, FINITE, new Z[0]);
    final A119461 seq = new A119461(7);
    for (Z k; (k = seq.next()) != null; ) {
      if (k.isProbablePrime()) {
        add(k);
      }
    }
  }
}
