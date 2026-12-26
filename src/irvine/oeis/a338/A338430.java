package irvine.oeis.a338;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A338430 Number of numbers less than sqrt(n) whose square does not divide n.
 * @author Gregory Morse
 */
public class A338430 extends LambdaSequence {

  /** Construct the sequence. */
  public A338430() {
    super(1, n -> Integers.SINGLETON.sum(1, Functions.SQRT.l(n) - 1,
      k -> n % (k * k) == 0 ? Z.ZERO : Z.ONE));
  }
}
