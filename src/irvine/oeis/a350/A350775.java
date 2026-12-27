package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.BalancedTernaryCode;
import irvine.oeis.LambdaSequence;

/**
 * A350775 The balanced ternary expansion of a(n) is obtained by multiplying adjacent digits in the balanced ternary expansion of n: a(Sum_{k &gt;= 0} t_k * 3^k) = Sum_{k &gt;= 0} t_k * t_{k+1} * 3^k (with -1 &lt;= t_k &lt;= 1 for any k &gt;= 0).
 * @author Gregory Morse
 */
public class A350775 extends LambdaSequence {

  /** Construct the sequence. */
  public A350775() {
    super(0, n -> {
      final String s = BalancedTernaryCode.encode(Z.valueOf(n)).toString(3);
      final StringBuilder t = new StringBuilder(s.length());
      for (int k = 1; k < s.length(); ++k) {
        t.append((s.charAt(k - 1) - '0') * (s.charAt(k) - '0') % 3);
      }
      return t.length() == 0 ? Z.ZERO : BalancedTernaryCode.decode(new Z(t, 3));
    });
  }
}
