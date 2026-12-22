package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A089526 Numbers n such that 2*p(n)+3 and 2*p(n+1)+3 are consecutive primes, where p(i) denotes the i-th prime.
 * @author Gregory Morse
 */
public class A089526 extends FilterSequence {

  /** Construct the sequence. */
  public A089526() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PRIME.z(n).multiply(2)
        .add(3).abs().isProbablePrime() && Functions.NEXT_PRIME.z(Functions.PRIME.z(n).multiply(2)
        .add(3)).equals(Functions.PRIME.z(n.add(1)).multiply(2).add(3)));
  }
}
