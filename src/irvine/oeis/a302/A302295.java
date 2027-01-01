package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A302295 a(n) is the period of the binary expansion of n (with leading zeros allowed).
 * @author Gregory Morse
 */
public class A302295 extends LambdaSequence {

  /** Construct the sequence. */
  public A302295() {
    super(0, n -> {
      final String s = Long.toBinaryString(n);
      for (int d = 1; d < s.length(); ++d) {
        if (s.regionMatches(0, s, d, s.length() - d)) {
          final int pad = (d - s.length() % d) % d;
          if (s.substring(s.length() - d, s.length() - d + pad).indexOf('1') < 0) {
            return Z.valueOf(d);
          }
        }
      }
      return Z.valueOf(s.length());
    });
  }
}
