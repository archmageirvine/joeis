package irvine.oeis.a283;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a112.A112368;

/**
 * A283563 Numbers n such that A112368(n) = Sum_{i=0..n} 2^i*i! is prime.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A283563 extends FiniteSequence {

  /** Construct the sequence. */
  public A283563() {
    super(1, FINITE, new Z[0]);
    final A112368 seq = new A112368();
    // 73 divides the sum at n = 72 and all later summands.
    for (int n = seq.getOffset(); n < 72; ++n) {
      final Z t = seq.next();
      if (t.isProbablePrime()) {
        add(Z.valueOf(n));
      }
    }
  }
}
