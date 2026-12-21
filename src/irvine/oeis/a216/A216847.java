package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A216847 Integers n such that 6n -/+ 1 and 30n -/+ 1 are all primes.
 * @author Gregory Morse
 */
public class A216847 extends FilterSequence {

  /** Construct the sequence. */
  public A216847() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.multiply(6).subtract(1).isProbablePrime() && n.multiply(6).add(1).isProbablePrime() && n
        .multiply(30).subtract(1).isProbablePrime() && n.multiply(30).add(1).isProbablePrime());
  }
}
