package irvine.oeis.a110;

import java.util.HashSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A110731 a(n) is the least term of the period of the sequence defined by t(1)=n; t(k) = t(k-1)/sod(t(k-1)) if t(k-1) is a multiple of sod(t(k-1)) or t(k-1)*sod(t(k-1)) otherwise, where sod(m)=A007953(m) is the sum of digits of m.
 * @author Gregory Morse
 */
public class A110731 extends LambdaSequence {

  /** Construct the sequence. */
  public A110731() {
    super(1, n -> {
      final HashSet<Z> seen = new HashSet<>();
      Z t = Z.valueOf(n);
      while (seen.add(t)) {
        t = step(t);
      }
      Z min = t;
      for (Z u = step(t); !u.equals(t); u = step(u)) {
        min = min.min(u);
      }
      return min;
    });
  }

  private static Z step(final Z t) {
    final Z d = Functions.DIGIT_SUM.z(t);
    return t.mod(d).isZero() ? t.divide(d) : t.multiply(d);
  }
}
