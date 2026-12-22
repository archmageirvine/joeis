package irvine.oeis.a255;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A255887 a(n) = 1 if the n-th prime is the sum of three squares, otherwise a(n) = 0.
 * @author Gregory Morse
 */
public class A255887 extends LambdaSequence {

  /** Construct the sequence. */
  public A255887() {
    super(1, n ->
      Z.valueOf(n).equals(Z.TWO) ? Z.ONE : (Functions.PRIME.z(n)
        .mod(Z.EIGHT).equals(Z.SEVEN) ? Z.ZERO : Z.ONE));
  }
}
