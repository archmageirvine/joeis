package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.base.StrongCoprimeStatistics;
import irvine.oeis.triangle.LambdaArray;

/**
 * A193804 Square array read by antidiagonals: S(n,k) = n - A193805(n,k).
 * @author Gregory Morse
 */
public class A193804 extends LambdaArray {

  /** Construct the sequence. */
  public A193804() {
    super(1, 1, 1, 1, (n, k) -> Z.valueOf(n - StrongCoprimeStatistics.restrictedTotient(n, k)));
  }
}
