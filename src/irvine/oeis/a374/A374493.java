package irvine.oeis.a374;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A374493 Number of ways of writing n^2 as a sum of 8 squares.
 * @author Gregory Morse
 */
public class A374493 extends LambdaSequence {

  /** Construct the sequence. */
  public A374493() {
    super(0, n -> {
      final Z m = Z.valueOf(n).square();
      return n == 0 ? Z.ONE : (m.isEven() ? Functions.SIGMA.z(3, m.divide2()).shiftLeft(4)
        .subtract(Functions.SIGMA.z(3, m)) : Functions.SIGMA.z(3, m)).shiftLeft(4);
    });
  }
}
