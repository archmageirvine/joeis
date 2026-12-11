package irvine.oeis.a396;

import irvine.math.z.Z;
import irvine.oeis.a001.A001028;
import irvine.oeis.triangle.EgfSubstitutionArray;

/**
 * A396970 Square array A(n,k), n &gt;= 1, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of e.g.f. B^k(x), where B(x) is the e.g.f. of A001028.
 * @author Gregory Morse
 */
public class A396970 extends EgfSubstitutionArray {

  /** Construct the sequence. */
  public A396970() {
    super(1, 1, 0, new A001028(), n -> n == 1 ? Z.ONE : Z.ZERO);
  }
}
