package irvine.oeis.a290;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A290047 Primes in A290046.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A290047 extends FiniteSequence {

  /** Construct the sequence. */
  public A290047() {
    super(1, FINITE, new Z[0]);
    final A290046 seq = new A290046();
    // 41 divides the sum at n = 26 and all later double factorials.
    for (int n = seq.getOffset(); n < 26; ++n) {
      final Z t = seq.next();
      if (t.isProbablePrime()) {
        add(t);
      }
    }
  }
}
