package irvine.oeis.a155;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A155776 Even indices of multidigit primes with digits in strictly increasing order.
 * @author Georg Fischer, Gregory Morse
 */
public class A155776 extends FiniteSequence {

  /** Construct the sequence. */
  public A155776() {
    super(1, FINITE, new Z[0]);
    final A155763 seq = new A155763();
    for (Z k; (k = seq.next()) != null; ) {
      if (k.compareTo(Z.FOUR) > 0 && k.isEven()) {
        add(k);
      }
    }
  }
}
