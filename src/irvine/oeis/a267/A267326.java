package irvine.oeis.a267;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A267326 Number of ways writing n^2 as a sum of four squares: a(n) = A000118(n^2).
 * @author Gregory Morse
 */
public class A267326 extends LambdaSequence {

  /** Construct the sequence. */
  public A267326() {
    super(0, n -> {
      final Z m = Z.valueOf(n).square();
      return n == 0 ? Z.ONE : Functions.SIGMA1.z(m).subtract(m.mod(4) == 0 ? Functions.SIGMA1.z(m
        .divide(4)).shiftLeft(2) : Z.ZERO).shiftLeft(3);
    });
  }
}
