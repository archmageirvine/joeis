package irvine.oeis.a299;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A299426 E.g.f. Sum_{n&gt;=0} Series_Reversion( x*exp(-n*x) )^n.
 * @author Gregory Morse
 */
public class A299426 extends LambdaSequence {

  /** Construct the sequence. */
  public A299426() {
    super(0, A299426::compute);
  }

  private static Z compute(final long n) {
    if (n == 0) {
      return Z.ONE;
    }
    final Z f = Functions.FACTORIAL.z(n);
    return f.add(Integers.SINGLETON.sum(1, n, k -> f.divide(Functions.FACTORIAL.z(k))
      .multiply(Z.valueOf(n).pow(k - 1)).multiply(Z.valueOf(n - k).pow(k + 1))));
  }
}
