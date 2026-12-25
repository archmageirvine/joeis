package irvine.oeis.a111;

import java.util.List;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;

/**
 * A111095 n = Sum_{b} c_b*b! in the factorial base rewritten by c_b-fold repetition of b, b=1,2,3,....
 * @author Gregory Morse
 */
public class A111095 extends LambdaSequence {

  /** Construct the sequence. */
  public A111095() {
    super(1, n -> entry(n));
  }

  private static Z entry(final long n) {

    final List<Z> digits = ZUtils.factorialBaseList(Z.valueOf(n));
    final StringBuilder result = new StringBuilder();
    for (int k = digits.size() - 1; k >= 0; --k) {
      result.append(Integer.toString(digits.size() - k).repeat(digits.get(k).intValueExact()));
    }
    return new Z(result.toString());
  }
}
