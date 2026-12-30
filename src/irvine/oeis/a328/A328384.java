package irvine.oeis.a328;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328384 If n is of the form p^p, a(n) = 0, otherwise a(n) gives the number of iterations of x -&gt; A003415(x) needed to reach the first number different from n which is either a prime, or whose degree (A051903) differs from the degree of n. If the degree of the final number is &lt;= that of n, then a(n) = -1 * iteration count.
 * @author Gregory Morse
 */
public class A328384 extends LambdaSequence {

  protected A328384(final boolean value) {
    super(1, n -> {
      Z x = Z.valueOf(n);
      final int degree = Jaguar.factor(x).maxExponent();
      int steps = 0;
      while (true) {
        final Z next = Functions.ARD.z(x);
        if (next.equals(x)) {
          return value ? x : Z.ZERO;
        }
        ++steps;
        final int d = next.isZero() ? -1 : Jaguar.factor(next).maxExponent();
        if (degree != d || next.isProbablePrime()) {
          return value ? next : Z.valueOf(d > degree ? steps : -steps);
        }
        x = next;
      }
    });
  }

  /** Construct the sequence. */
  public A328384() {
    this(false);
  }
}
