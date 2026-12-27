package irvine.oeis.a285;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a217.A217723;

/**
 * A285528 Numbers n such that A217723(n) (sum of first n primorial numbers minus 1) is prime.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A285528 extends FiniteSequence {

  /** Construct the sequence. */
  public A285528() {
    super(1, FINITE, new Z[0]);
    final A217723 seq = new A217723();
    // The 90th prime, 463, divides the sum minus one at n = 89 and all later primorials.
    for (int n = seq.getOffset(); n < 89; ++n) {
      final Z t = seq.next();
      if (t.isProbablePrime()) {
        add(Z.valueOf(n));
      }
    }
  }
}
