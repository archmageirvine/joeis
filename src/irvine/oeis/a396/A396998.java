package irvine.oeis.a396;

import irvine.math.z.Z;
import irvine.oeis.a214.A214645;
import irvine.oeis.triangle.EgfSubstitutionArray;

/**
 * A396998 Square array A(n,k), n &gt;= 1, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of e.g.f. F^k(x), where F(x) is the e.g.f. of A214645.
 * @author Gregory Morse
 */
public class A396998 extends EgfSubstitutionArray {

  /** Construct the sequence. */
  public A396998() {
    super(1, 1, 0, new A214645(), n -> n == 1 ? Z.ONE : Z.ZERO);
  }
}
