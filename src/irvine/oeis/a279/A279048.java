package irvine.oeis.a279;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A279048 a(n) = 0 whenever n is a practical number (A005153) otherwise least powers of 2 that when multiplied by n becomes practical.
 * @author Gregory Morse
 */
public class A279048 extends LambdaSequence {

  /** Construct the sequence. */
  public A279048() {
    super(1, n -> {
      Z v = Z.valueOf(n);
      long k = 0;
      while (!Predicates.PRACTICAL.is(v)) {
        ++k;
        v = v.multiply2();
      }
      return Z.valueOf(k);
    });
  }
}
