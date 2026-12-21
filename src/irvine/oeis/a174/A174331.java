package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A174331 n such that tau(Fibonacci(n)) is a perfect square.
 * @author Gregory Morse
 */
public class A174331 extends FilterSequence {

  /** Construct the sequence. */
  public A174331() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(0, Functions.FIBONACCI.z(n)).isSquare());
  }
}
