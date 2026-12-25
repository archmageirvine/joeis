package irvine.oeis.a385;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A385366 a(n) = Sum_{permutations p of [n]} des(p^2), where des(p) is the number of descents of p.
 * @author Gregory Morse
 */
public class A385366 extends LambdaSequence {

  /** Construct the sequence. */
  public A385366() {
    super(1, n -> n <= 2 ? Z.ZERO : Functions.FACTORIAL.z(n - 1)
      .multiply(Z.valueOf(n).multiply(n - 1).subtract(4)).divide2());
  }
}
