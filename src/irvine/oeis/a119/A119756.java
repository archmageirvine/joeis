package irvine.oeis.a119;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A119756 Numerator of n/1^n + (n-1)/2^n + (n-2)/3^n + ... + 2/(n-1)^n + 1/n^n.
 * @author Gregory Morse
 */
public class A119756 extends LambdaSequence {

  /** Construct the sequence. */
  public A119756() {
    super(1, n ->
      Rationals.SINGLETON.sum(1, n, i -> new Q(Z.valueOf(n).add(1).subtract(i), Z.valueOf(i)
        .pow(n))).num());
  }
}
