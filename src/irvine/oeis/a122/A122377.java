package irvine.oeis.a122;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122377 a(n) is the n-th term in periodic sequence repeating the divisors of n in increasing order.
 * @author Gregory Morse
 */
public class A122377 extends LambdaSequence {

  protected A122377(final int shift) {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      return d[(int) ((n + shift) % d.length)];
    });
  }

  /** Construct the sequence. */
  public A122377() {
    this(-1);
  }
}
