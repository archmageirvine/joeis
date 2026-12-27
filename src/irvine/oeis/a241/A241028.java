package irvine.oeis.a241;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A241028 Numbers n such that prime(n)^2 - 2*n is not prime.
 * @author Gregory Morse
 */
public class A241028 extends FilterSequence {

  /** Construct the sequence. */
  public A241028() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> !Functions.PRIME.z(n).square().subtract(n.multiply(2)).isProbablePrime());
  }
}
