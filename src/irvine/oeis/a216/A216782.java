package irvine.oeis.a216;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A216782 Numbers such that numerator(sigma(n)/n) is even and denominator(sigma(n)/n) is odd.
 * @author Gregory Morse
 */
public class A216782 extends FilterSequence {

  /** Construct the sequence. */
  public A216782() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(Functions.SIGMA.z(1, n), n).num().isEven() && new Q(Functions.SIGMA.z(1, n), n).den().isOdd());
  }
}
