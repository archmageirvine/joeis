package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A112529 Numbers k such that prime(k) +- 2*k are both primes.
 * @author Gregory Morse
 */
public class A112529 extends FilterSequence {

  /** Construct the sequence. */
  public A112529() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PRIME.z(n).add(n.multiply(2)).isProbablePrime() && Functions.PRIME.z(n).subtract(n
        .multiply(2)).isProbablePrime());
  }
}
