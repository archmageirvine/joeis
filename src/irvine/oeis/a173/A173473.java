package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A173473 n-th prime^2-2*n is prime.
 * @author Gregory Morse
 */
public class A173473 extends FilterSequence {

  /** Construct the sequence. */
  public A173473() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PRIME.z(n).square().subtract(n.multiply(2)).isProbablePrime());
  }
}
