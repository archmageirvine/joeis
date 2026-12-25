package irvine.oeis.a239;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A239971 Least k&gt;1 such that triangular(n) + triangular(n+k) is a square.
 * @author Gregory Morse
 */
public class A239971 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    final long n = ++mN;
    final Z t = Functions.TRIANGULAR.z(n);
    long k = 1;
    // Besides k=1, the Pell transform gives a square at k=6*n+8.
    do {
      ++k;
    } while (!t.add(Functions.TRIANGULAR.z(n + k)).isSquare());
    return Z.valueOf(k);
  }
}
