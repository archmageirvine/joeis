package irvine.oeis.a229;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A229338 Product of products of elements of subsets of divisors of n.
 * @author Gregory Morse
 */
public class A229338 extends LambdaSequence {

  /** Construct the sequence. */
  public A229338() {
    super(1, n -> {
      final long tau = Functions.SIGMA0.l(n);
      return n == 1 ? Z.ONE : Z.valueOf(n).pow(Z.valueOf(tau).shiftLeft(tau - 2));
    });
  }
}
