package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A121240 Numerator of sum_{k=1..n} 1/2^prime(k).
 * @author Gregory Morse
 */
public class A121240 extends LambdaSequence {

  /** Construct the sequence. */
  public A121240() {
    super(1, n ->
      Rationals.SINGLETON.sum(1, n, k -> new Q(1, Z.TWO.pow(Functions.PRIME.z(k)))).num());
  }
}
