package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A357076 Numbers k sandwiched between twin primes, such that k times the reverse of k is also sandwiched between twin primes.
 * @author Gregory Morse
 */
public class A357076 extends FilterSequence {

  /** Construct the sequence. */
  public A357076() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.subtract(1).isProbablePrime() && n.add(1).isProbablePrime() && n.multiply(Functions.REVERSE.z(10,
        n)).subtract(1).isProbablePrime() && n.multiply(Functions.REVERSE.z(10, n))
        .add(1).isProbablePrime());
  }
}
