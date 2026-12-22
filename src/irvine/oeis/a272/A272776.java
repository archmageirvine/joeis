package irvine.oeis.a272;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A272776 Numbers k such that phi(Fibonacci(k)) is a square.
 * @author Gregory Morse
 */
public class A272776 extends FilterSequence {

  /** Construct the sequence. */
  public A272776() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PHI.z(Functions.FIBONACCI.z(n)).isSquare());
  }
}
