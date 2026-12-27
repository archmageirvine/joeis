package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.base.StrongCoprimeStatistics;
import irvine.oeis.triangle.LambdaArray;

/**
 * A193805 Square array read by antidiagonals: S(n,k) is the number of m which are prime to n and are not strong divisors of k.
 * @author Gregory Morse
 */
public class A193805 extends LambdaArray {

  /** Construct the sequence. */
  public A193805() {
    super(1, 1, 1, 1, (n, k) -> Z.valueOf(StrongCoprimeStatistics.restrictedTotient(n, k)));
  }
}
