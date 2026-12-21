package irvine.oeis.a345;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a000.A000040;

/**
 * A345985 Hamming distance between prime(n) and prime(n+1) in base 10.
 * @author Gregory Morse
 */
public class A345985 extends Combiner {

  /** Construct the sequence. */
  public A345985() {
    super(1, new A000040(), new A000040().skip(), (p, q) -> {
      final String a = p.toString();
      final String b = q.toString();
      int distance = b.length() - a.length();
      for (int k = 0; k < a.length(); ++k) {
        if (a.charAt(k) != b.charAt(k)) {
          ++distance;
        }
      }
      return Z.valueOf(distance);
    });
  }
}
