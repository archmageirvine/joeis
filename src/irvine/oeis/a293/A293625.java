package irvine.oeis.a293;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A293625 Generators of Fermat pseudoprimes to base 2 that are square pyramidal numbers: numbers k such that 12*k+1, 18*k+1 and 36*k+1 are all primes.
 * @author Gregory Morse
 */
public class A293625 extends FilterSequence {

  /** Construct the sequence. */
  public A293625() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.multiply(12).add(1).isProbablePrime() && n.multiply(18).add(1).isProbablePrime() && n
        .multiply(36).add(1).isProbablePrime());
  }
}
