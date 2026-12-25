package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.WythoffRows;

/**
 * A360379 a(n) = number of the antidiagonal of the Wythoff array (A035513) that includes prime(n).
 * @author Gregory Morse
 */
public class A360379 extends LambdaSequence {

  private static Z coordinate(final long n) {
    final Z[] p = WythoffRows.position(Functions.PRIME.z(n));
    return p[0].add(p[1]).subtract(1);
  }

  /** Construct the sequence. */
  public A360379() {
    super(1, A360379::coordinate);
  }
}
