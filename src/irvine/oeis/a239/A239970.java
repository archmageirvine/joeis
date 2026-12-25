package irvine.oeis.a239;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A239970 Least positive k such that triangular(k) + triangular(n+k) is a triangular number (A000217).
 * @author Gregory Morse
 */
public class A239970 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    final long n = ++mN;
    long k = 0;
    // The Pell transform of the k=0 solution gives another at k=3*n+2.
    do {
      ++k;
    } while (!Functions.TRIANGULAR.z(k).add(Functions.TRIANGULAR.z(n + k)).multiply(8).add(1).isSquare());
    return Z.valueOf(k);
  }
}
