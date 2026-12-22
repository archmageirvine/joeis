package irvine.oeis.a272;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A272339 First differences of 1/p(n), reciprocal of the number p(n) of unrestricted partitions of n (negated numerator).
 * @author Gregory Morse
 */
public class A272339 extends LambdaSequence {

  /** Construct the sequence. */
  public A272339() {
    super(0, n ->
      new Q(1, Functions.PARTITIONS.z(Z.valueOf(n).add(1))).subtract(new Q(1,
        Functions.PARTITIONS.z(n))).num().negate());
  }
}
