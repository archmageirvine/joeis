package irvine.oeis.a370;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A370932 For any number n &gt;= 0 with ternary expansion Sum_{i &gt;= 0} t_i * 3^i, a(n) = Sum_{i &gt;= 0} ((Sum_{j &gt;= 0} (-1)^j * t_{i+j}) mod 3) * 3^i.
 * @author Gregory Morse
 */
public class A370932 extends LambdaSequence {

  /** Construct the sequence. */
  public A370932() {
    super(0, n -> {
      final String s = Long.toString(n, 3);
      final StringBuilder t = new StringBuilder(s.length());
      int previous = 0;
      for (int k = 0; k < s.length(); ++k) {
        previous = (s.charAt(k) - '0' - previous + 3) % 3;
        t.append(previous);
      }
      return new Z(t, 3);
    });
  }
}
