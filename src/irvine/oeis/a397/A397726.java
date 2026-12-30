package irvine.oeis.a397;

import irvine.math.z.Z;
import irvine.oeis.recur.MexSequence;

/**
 * A397726 a(0) = 0; for k = 0, 1, ..., append a(k) + r^2 and a(k) + s^2 with 0 &lt; r &lt; s as small as possible so as to avoid duplicates.
 * @author Gregory Morse
 */
public class A397726 extends MexSequence {

  /** Construct the sequence. */
  public A397726() {
    super(0, (s, n) -> {
      final Z t = s.a((n - 1) / 2);
      long k = 1;
      while (s.contains(t.add(k * k))) {
        ++k;
      }
      return t.add(k * k);
    }, "0");
  }
}
