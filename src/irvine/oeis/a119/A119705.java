package irvine.oeis.a119;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A119705 Primes p such that the number of divisors of p+1 equals number of divisors of p+2.
 * @author Gregory Morse
 */
public class A119705 extends FilterSequence {

  /** Construct the sequence. */
  public A119705() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.isProbablePrime() && Functions.SIGMA.z(0, n.add(1)).equals(Functions.SIGMA.z(0, n.add(2))));
  }
}
