package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A235592 Numbers k such that k*(k+1) - prime(k) is prime.
 * @author Gregory Morse
 */
public class A235592 extends FilterSequence {

  /** Construct the sequence. */
  public A235592() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.multiply(n.add(1)).subtract(Functions.PRIME.z(n)).isProbablePrime());
  }
}
