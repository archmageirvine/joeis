package irvine.oeis.a161;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A161619 The absolute value of A161361(n)/(n+1).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A161619 extends FiniteSequence {

  /** Construct the sequence. */
  public A161619() {
    super(0, FINITE, new Z[0]);
    final A161361 seq = new A161361();
    for (int n = 1; ; ++n) {
      final Z[] qr = seq.next().abs().divideAndRemainder(Z.valueOf(n));
      if (!qr[1].isZero()) {
        return;
      }
      add(qr[0]);
    }
  }
}
