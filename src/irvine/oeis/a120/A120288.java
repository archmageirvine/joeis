package irvine.oeis.a120;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A120288 Numerator of 1/n^4 + 2/(n-1)^4 + 3/(n-2)^4 +...+ (n-1)/2^4 + n.
 * @author Gregory Morse
 */
public class A120288 extends LambdaSequence {

  /** Construct the sequence. */
  public A120288() {
    super(1, n ->
      Rationals.SINGLETON.sum(1, n, k -> Rationals.SINGLETON.sum(1, k, i -> new Q(1, Z.valueOf(i)
        .pow(4)))).num());
  }
}
