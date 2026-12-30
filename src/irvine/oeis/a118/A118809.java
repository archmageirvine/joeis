package irvine.oeis.a118;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.recur.MexSequence;

/**
 * A118809 a(1) = 1. a(n) = (number of earlier terms which divide n)th positive integer not occurring among the earlier terms of the sequence.
 * @author Gregory Morse
 */
public class A118809 extends MexSequence {

  /** Construct the sequence. */
  public A118809() {
    super(1, (s, n) -> {
      int count = 0;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (s.contains(d)) {
          ++count;
        }
      }
      return s.mex(count);
    }, "1");
  }
}
