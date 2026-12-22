package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A353074 Numbers that differ from their prime neighbors by distinct squares.
 * @author Gregory Morse
 */
public class A353074 extends FilterSequence {

  /** Construct the sequence. */
  public A353074() {
    super(1, new LambdaSequence(3, Z::valueOf), n ->
      Functions.NEXT_PRIME.z(n).subtract(n).isSquare() && n
        .subtract(Functions.PRIME.z(Functions.PRIME_PI.z(Functions.NEXT_PRIME.z(n.subtract(1)))
        .subtract(1))).isSquare() && !Functions.NEXT_PRIME.z(n).subtract(n).equals(n
        .subtract(Functions.PRIME.z(Functions.PRIME_PI.z(Functions.NEXT_PRIME.z(n.subtract(1)))
        .subtract(1)))));
  }
}
