package irvine.oeis.a276;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A276466 a(n) = numerator of Sum_{d|n} 0.d.
 * @author Gregory Morse
 */
public class A276466 extends LambdaSequence {

  /** Construct the sequence. */
  public A276466() {
    super(1, n ->
      Rationals.SINGLETON.sumdiv(n, i -> new Q(Z.valueOf(i)).divide(new Q(Z.valueOf(10))
        .pow(Functions.DIGIT_LENGTH.i(10, Z.valueOf(i))))).num());
  }
}
