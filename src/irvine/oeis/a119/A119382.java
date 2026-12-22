package irvine.oeis.a119;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A119382 Indices j of prime numbers p(j) such that (p(j-1) + p(j+2)) / p(j) = 2.
 * @author Gregory Morse
 */
public class A119382 extends FilterSequence {

  /** Construct the sequence. */
  public A119382() {
    super(1, new LambdaSequence(2, Z::valueOf), n ->
      new Q(Functions.PRIME.z(n.subtract(1)).add(Functions.PRIME.z(n.add(2))),
        Functions.PRIME.z(n)).equals(new Q(Z.valueOf(2))));
  }
}
