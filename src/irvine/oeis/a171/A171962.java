package irvine.oeis.a171;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A171962 a(n) = floor(Fibonacci(n)^(1/Pi)).
 * @author Gregory Morse
 */
public class A171962 extends LambdaSequence {

  /** Construct the sequence. */
  public A171962() {
    super(0, n -> n == 0 ? Z.ZERO : n <= 2 ? Z.ONE : CR.valueOf(Functions.FIBONACCI.z(n)).log().divide(CR.PI).exp().floor());
  }
}
