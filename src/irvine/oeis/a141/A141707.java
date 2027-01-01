package irvine.oeis.a141;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A141707 Least k&gt;0 such that (2n-1)k is palindromic in base 2.
 * @author Gregory Morse
 */
public class A141707 extends LambdaSequence {

  /** Construct the sequence. */
  public A141707() {
    super(1, n -> {
      final long m = 2 * n - 1;
      long k = 1;
      while (!Predicates.PALINDROME.is(2, Math.multiplyExact(m, k))) {
        k += 2;
      }
      return Z.valueOf(k);
    });
  }
}
