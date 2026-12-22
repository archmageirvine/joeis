package irvine.oeis.a105;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A105410 Numbers k such that prime(k)-2 and prime(k+3)-2 are both primes.
 * @author Gregory Morse
 */
public class A105410 extends FilterSequence {

  /** Construct the sequence. */
  public A105410() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PRIME.z(n).subtract(2).isProbablePrime() && Functions.PRIME.z(n.add(3))
        .subtract(2).isProbablePrime());
  }
}
