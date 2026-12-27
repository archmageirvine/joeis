package irvine.oeis.a290;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A290045 Primes in A290044.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A290045 extends FiniteSequence {

  /** Construct the sequence. */
  public A290045() {
    super(1, FINITE, new Z[0]);
    final A290044 seq = new A290044();
    // 19 divides the sum at n = 20 and all later double factorials.
    for (int n = seq.getOffset(); n < 20; ++n) {
      final Z t = seq.next();
      if (t.isPrime()) {
        add(t);
      }
    }
  }
}
