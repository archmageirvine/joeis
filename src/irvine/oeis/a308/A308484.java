package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.triangle.EgfLogarithmArray;

/**
 * A308484 Square array A(n,k), n &gt;= 1, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f. log(1 + Sum_{j&gt;=1} j^k * x^j/j!).
 * @author Gregory Morse
 */
public class A308484 extends EgfLogarithmArray {

  /** Construct the sequence. */
  public A308484() {
    super(1, 1, 0, (n, k) -> Z.valueOf(n).pow(k));
  }
}
