package irvine.oeis.a276;

import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;

/**
 * A276089 Factorial base representation of n is aerated (and then converted back to decimal): for n = sum_{i=1..} digit(i)*i! (with each digit(i) &lt;= i), a(n) = sum_{i=1..} digit(i)*(2i-1)!.
 * @author Gregory Morse
 */
public class A276089 extends LambdaSequence {

  /** Construct the sequence. */
  public A276089() {
    super(0, n -> entry(n));
  }

  private static Z entry(final long n) {

    final List<Z> d = ZUtils.factorialBaseList(Z.valueOf(n));
    Z sum = Z.ZERO;
    for (int k = 0; k < d.size(); ++k) {
      sum = sum.add(d.get(k).multiply(Functions.FACTORIAL.z(2L * (d.size() - k) - 1)));
    }
    return sum;
  }
}
