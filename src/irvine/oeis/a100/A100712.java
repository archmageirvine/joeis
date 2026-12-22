package irvine.oeis.a100;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A100712 Numbers n such that n*(n-1)-1 and n*(n+1)+1 are both primes.
 * @author Gregory Morse
 */
public class A100712 extends FilterSequence {

  /** Construct the sequence. */
  public A100712() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.multiply(n.subtract(1)).subtract(1).isProbablePrime() && n.multiply(n.add(1))
        .add(1).isProbablePrime());
  }
}
