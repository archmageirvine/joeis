package irvine.oeis.a181;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A181426 Numerator of Sum_{k=1..n} k^4 / Product_{k=1..n} k^4.
 * @author Gregory Morse
 */
public class A181426 extends LambdaSequence {

  /** Construct the sequence. */
  public A181426() {
    super(1, n ->
      new Q(Integers.SINGLETON.sum(1, n, k -> Z.valueOf(k).pow(4)), Integers.SINGLETON.product(1, n,
        k -> Z.valueOf(k).pow(4))).num());
  }
}
