package irvine.oeis.a284;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A284091 Indices n where prime(n) + 2*prime(n+1) and 2*prime(n) + prime(n+1) have the same number of prime divisors counted with multiplicity.
 * @author Gregory Morse
 */
public class A284091 extends FilterSequence {

  /** Construct the sequence. */
  public A284091() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(Functions.PRIME.z(n).multiply(2).add(Functions.PRIME.z(n
        .add(1)))).equals(Functions.BIG_OMEGA.z(Functions.PRIME.z(n).add(Functions.PRIME.z(n.add(1))
        .multiply(2)))));
  }
}
