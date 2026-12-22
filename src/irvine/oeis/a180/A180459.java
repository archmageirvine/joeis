package irvine.oeis.a180;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A180459 Sampling n numbers between 1 and a(n)-1, you are guaranteed to always find two subsets whose sums are equal.
 * @author Gregory Morse
 */
public class A180459 extends LambdaSequence {

  /** Construct the sequence. */
  public A180459() {
    super(3, n ->
      new Q(Z.ONE.shiftLeft(n)).add(new Q(Z.valueOf(n).subtract(1).multiply(n), 2)).subtract(2)
        .divide(n).ceiling());
  }
}
