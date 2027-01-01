package irvine.oeis.a385;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A385215 Number of maximal sparse submultisets of the prime indices of n, where a multiset is sparse iff 1 is not a first difference.
 * @author Gregory Morse
 */
public class A385215 extends LambdaSequence {

  /** Construct the sequence. */
  public A385215() {
    super(1, n -> {
      // Each maximal set takes all copies of its selected indices.
      // On a path the first selected vertex is either the first or the second.
      Z product = Z.ONE;
      Z a = Z.ZERO;
      Z b = Z.ONE;
      Z c = Z.ONE;
      long prev = 0;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        final long i = Functions.PRIME_PI.l(p);
        if (i != prev + 1) {
          product = product.multiply(c);
          a = Z.ZERO;
          b = Z.ONE;
          c = Z.ONE;
        }
        final Z next = a.add(b);
        a = b;
        b = c;
        c = next;
        prev = i;
      }
      return product.multiply(c);
    });
  }
}
