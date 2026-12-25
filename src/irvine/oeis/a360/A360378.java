package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.triangle.WythoffRows;

/**
 * A360378 a(n) = number of the column of the Wythoff array (A035513) that includes prime(n).
 * @author Gregory Morse
 */
public class A360378 extends LambdaSequence {

  private static Z coordinate(final long n) {
    final Z[] p = WythoffRows.position(Functions.PRIME.z(n));
    return p[1];
  }

  /** Construct the sequence. */
  public A360378() {
    super(1, A360378::coordinate);
  }
}
