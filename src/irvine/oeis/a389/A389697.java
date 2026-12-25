package irvine.oeis.a389;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A389697 a(n) = Sum_{k=0..floor(n/2)} (-1)^k * (3*k+1) * binomial(3*n-3*k+1,n-2*k)/(3*n-3*k+1).
 * @author Gregory Morse
 */
public class A389697 extends LambdaSequence {

  /** Construct the sequence. */
  public A389697() {
    super(0, A389697::compute);
  }

  private static Z compute(final long n) {
    long a = 3 * n + 1;
    long b = n;
    Z c = Binomial.binomial(a, b);
    Z sum = Z.ZERO;
    boolean add = true;
    while (true) {
      // (a - 3*b) * binomial(a,b) / a is an integer.
      final Z term = c.multiply(a - 3 * b).divide(a);
      sum = add ? sum.add(term) : sum.subtract(term);
      if (b < 2) {
        return sum;
      }
      c = c.multiply(b).multiply(b - 1).multiply(a - b)
        .divide(Z.valueOf(a).multiply(a - 1).multiply(a - 2));
      a -= 3;
      b -= 2;
      add = !add;
    }
  }
}
