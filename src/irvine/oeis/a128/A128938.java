package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A128938 Numbers n such that n(n+1) plus the n-th prime is a prime.
 * @author Gregory Morse
 */
public class A128938 extends FilterSequence {

  /** Construct the sequence. */
  public A128938() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.multiply(n.add(1)).add(Functions.PRIME.z(n)).isProbablePrime());
  }
}
