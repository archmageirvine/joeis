package irvine.oeis.a216;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A216512 Number of nonnegative integer solutions to the equation a^2 + 7*b^2 = n.
 * @author Gregory Morse
 */
public class A216512 extends LambdaSequence {

  /** Construct the sequence. */
  public A216512() {
    super(1, n -> Integers.SINGLETON.sum(0, Functions.SQRT.l(n / 7),
      k -> Z.valueOf(n - 7 * k * k).isSquare() ? Z.ONE : Z.ZERO));
  }
}
