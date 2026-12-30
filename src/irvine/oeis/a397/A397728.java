package irvine.oeis.a397;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.MexSequence;

/**
 * A397728 a(0) = 0, a(1) = 1; for k = 0, 1, ..., append a(k) + p and a(k) + q with 0 &lt; p &lt; q two prime numbers as small as possible so as to avoid duplicates.
 * @author Gregory Morse
 */
public class A397728 extends MexSequence {

  /** Construct the sequence. */
  public A397728() {
    super(0, (s, n) -> {
      final Z t = s.a((n - 2) / 2);
      long p = 2;
      while (s.contains(t.add(p))) {
        p = Functions.NEXT_PRIME.l(p);
      }
      return t.add(p);
    }, "0, 1");
  }
}
