package irvine.oeis.a294;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A294640 G.f. A(x) = Sum_{n&gt;=0} x^n/a(n) satisfies: A(x) = A(x^2) + Integral A(x^2) dx.
 * @author Gregory Morse
 */
public class A294640 extends LambdaSequence {

  /** Construct the sequence. */
  public A294640() {
    super(0, A294640::compute);
  }

  private static Z compute(final long n) {
    Z value = Z.ONE;
    for (long k = n; k != 0; k >>>= 1) {
      if ((k & 1) == 1) {
        value = value.multiply(k);
      }
    }
    return value;
  }
}
