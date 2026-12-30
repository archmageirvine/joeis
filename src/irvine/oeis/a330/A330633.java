package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A330633 The concatenation of the products of every pair of consecutive digits of n (with a(n) = 0 for 0 &lt;= n &lt;= 9).
 * @author Gregory Morse
 */
public class A330633 extends LambdaSequence {

  /** Construct the sequence. */
  public A330633() {
    super(0, n -> {
      final String s = n.toString();
      final StringBuilder sb = new StringBuilder("0");
      for (int k = 1; k < s.length(); ++k) {
        sb.append((s.charAt(k - 1) - '0') * (s.charAt(k) - '0'));
      }
      return new Z(sb.toString());
    });
  }
}
