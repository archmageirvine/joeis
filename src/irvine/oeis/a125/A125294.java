package irvine.oeis.a125;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A125294 Numerator of (Sum_{k=1..n} k^2) / (Product_{k=1..n} k^2).
 * @author Gregory Morse
 */
public class A125294 extends LambdaSequence {

  /** Construct the sequence. */
  public A125294() {
    super(1, n ->
      new Q(Integers.SINGLETON.sum(1, n, k -> Z.valueOf(k).square()), Integers.SINGLETON.product(1, n,
        k -> Z.valueOf(k).square())).num());
  }
}
