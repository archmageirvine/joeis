package irvine.oeis.a180;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A180656 Squarefree semiprimes k such that (m+1)^2-k is also a square, where m = ceiling(sqrt(k)).
 * @author Gregory Morse
 */
public class A180656 extends FilterSequence {

  /** Construct the sequence. */
  public A180656() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).equals(Z.valueOf(2)) && Predicates.SQUARE_FREE.is(n) && (n.isZero() ? Z.ZERO : n.subtract(1).sqrt().add(1)).add(1).pow(2).subtract(n).isSquare());
  }
}
