package irvine.oeis.a120;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A120628 Primes such that their double is 1 away from a prime number.
 * @author Gregory Morse
 */
public class A120628 extends FilterSequence {

  /** Construct the sequence. */
  public A120628() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.isProbablePrime() && (n.multiply(2).subtract(1).isProbablePrime() || n.multiply(2)
        .add(1).isProbablePrime()));
  }
}
