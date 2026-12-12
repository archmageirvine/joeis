package irvine.oeis.a397;

import irvine.math.z.Z;
import irvine.oeis.a396.A396996;
import irvine.oeis.triangle.EgfSubstitutionArray;

/**
 * A397000 Square array A(n,k), n &gt;= 1, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of e.g.f. F^k(x), where F(x) is the e.g.f. of A396996.
 * @author Gregory Morse
 */
public class A397000 extends EgfSubstitutionArray {

  /** Construct the sequence. */
  public A397000() {
    super(1, 1, 0, new A396996(), n -> n == 1 ? Z.ONE : Z.ZERO);
  }
}
