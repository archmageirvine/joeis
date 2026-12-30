package irvine.oeis.a226;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A226377 Lucas numbers differences triangle T(n,k), k&lt;=n, where column k+1 holds the k-th differences of A000204, read by rows.
 * @author Gregory Morse
 */
public class A226377 extends Triangle {

  /** Construct the sequence. */
  public A226377() {
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? Functions.LUCAS.z(n + 1) : get(n, k - 1).subtract(get(n - 1, k - 1));
  }
}
