package irvine.oeis.a257;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A257834 a(n) = 1 if n-th prime is == +1 or -1 mod 12; -1 if n-th prime is == 5 or 7 mod 12; and 0 if n-th prime is 2 or 3.
 * @author Gregory Morse
 */
public class A257834 extends LambdaSequence {

  /** Construct the sequence. */
  public A257834() {
    super(1, n -> n <= 2 ? Z.ZERO : Functions.JACOBI.z(Z.THREE, Functions.PRIME.z(n)));
  }
}
