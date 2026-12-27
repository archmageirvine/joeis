package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A108809 Numbers n such that both n+(n-1)^2 and n+(n+1)^2 are primes.
 * @author Gregory Morse
 */
public class A108809 extends FilterSequence {

  /** Construct the sequence. */
  public A108809() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.square().subtract(n).add(1).isProbablePrime() && n.square().add(n.multiply(3))
        .add(1).isProbablePrime());
  }
}
