package irvine.oeis.a379;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A379604 a(n) is the maximum number of items in a bucket for the bucket sort algorithm with input {0, 1, ..., n-1} and B = floor(sqrt(n)) buckets.
 * @author Gregory Morse
 */
public class A379604 extends LambdaSequence {

  /** Construct the sequence. */
  public A379604() {
    super(1, n -> new Q(Z.valueOf(n).subtract(1), Functions.SQRT.z(n)).floor().add(1));
  }
}
