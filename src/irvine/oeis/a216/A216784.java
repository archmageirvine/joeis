package irvine.oeis.a216;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A216784 a(n) is the number of distinct prime divisors of n^2 + 1 of the form m^2 + 1.
 * @author Gregory Morse
 */
public class A216784 extends LambdaSequence {

  /** Construct the sequence. */
  public A216784() {
    super(1, n -> {
      long count = 0;
      for (final Z p : Jaguar.factor(Z.valueOf(n).square().add(1)).toZArray()) {
        if (p.subtract(1).isSquare()) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
