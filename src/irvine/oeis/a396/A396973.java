package irvine.oeis.a396;

import irvine.math.z.Z;
import irvine.oeis.triangle.EgfDerivativeRoot;
import irvine.oeis.triangle.EgfSubstitutionArray;

/**
 * A396973 Square array A(n,k), n &gt;= 1, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of e.g.f. B^k(x), where B(x) is the e.g.f. of A395269.
 * @author Gregory Morse
 */
public class A396973 extends EgfSubstitutionArray {

  /** Construct the sequence. */
  public A396973() {
    super(1, 1, 0, new EgfDerivativeRoot(5, false), n -> n == 1 ? Z.ONE : Z.ZERO);
  }
}
