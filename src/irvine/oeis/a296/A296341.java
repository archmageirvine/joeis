package irvine.oeis.a296;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A296341 Least number k such that the arithmetic derivatives of the composite numbers k-n and k+n are equal.
 * @author Gregory Morse
 */
public class A296341 extends LambdaSequence {

  /** Construct the sequence. */
  public A296341() {
    super(1, n -> {
      long k = n + 3;
      do {
        ++k;
      } while (Predicates.PRIME.is(k - n) || Predicates.PRIME.is(k + n)
        || !Functions.ARD.z(k - n).equals(Functions.ARD.z(k + n)));
      return Z.valueOf(k);
    });
  }
}
