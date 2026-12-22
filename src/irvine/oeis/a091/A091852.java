package irvine.oeis.a091;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A091852 Numerator of Sum_{i=1..n} prime(i)/prime(i+1).
 * @author Gregory Morse
 */
public class A091852 extends LambdaSequence {

  /** Construct the sequence. */
  public A091852() {
    super(1, n ->
      Rationals.SINGLETON.sum(1, n, i -> new Q(Functions.PRIME.z(i), Functions.PRIME.z(Z.valueOf(i)
        .add(1)))).num());
  }
}
