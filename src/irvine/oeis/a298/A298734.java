package irvine.oeis.a298;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A298734 a(n) = n-th term in periodic sequence repeating the divisors of n in decreasing order.
 * @author Gregory Morse
 */
public class A298734 extends LambdaSequence {

  /** Construct the sequence. */
  public A298734() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      return d[d.length - 1 - (int) ((n - 1) % d.length)];
    });
  }
}
