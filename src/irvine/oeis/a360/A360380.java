package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.WythoffRows;

/**
 * A360380 a(n) = number of the diagonal of the Wythoff array, A035513, that includes prime(n). See Comments.
 * @author Gregory Morse
 */
public class A360380 extends LambdaSequence {

  private static Z coordinate(final long n) {
    final Z[] p = WythoffRows.position(Functions.PRIME.z(n));
    return p[1].subtract(p[0]);
  }

  /** Construct the sequence. */
  public A360380() {
    super(1, A360380::coordinate);
  }
}
