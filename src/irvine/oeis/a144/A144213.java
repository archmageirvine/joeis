package irvine.oeis.a144;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A144213 Primes with a prime number of 0's in their binary representations.
 * @author Gregory Morse
 */
public class A144213 extends FilterSequence {

  /** Construct the sequence. */
  public A144213() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Z.valueOf(n.bitLength()).subtract(n.bitCount()).isProbablePrime() && n.isProbablePrime());
  }
}
