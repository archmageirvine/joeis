package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.triangle.EgfLogarithmArray;

/**
 * A308460 Square array A(n,k), n &gt;= 1, k &gt;= 1, read by antidiagonals, where column k is the expansion of e.g.f. log(Sum_{j&gt;=0} k^binomial(j,2) * x^j/j!).
 * @author Gregory Morse
 */
public class A308460 extends EgfLogarithmArray {

  /** Construct the sequence. */
  public A308460() {
    super(1, 1, 1, (n, k) -> Z.valueOf(k).pow((long) n * (n - 1) / 2));
  }
}
