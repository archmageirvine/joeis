package irvine.oeis.a397;

import irvine.math.z.Z;
import irvine.oeis.a396.A396996;
import irvine.oeis.triangle.EgfSubstitutionArray;

/**
 * A397001 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of e.g.f. exp(F^k(x)), where F(x) is the e.g.f. of A396996.
 * @author Gregory Morse
 */
public class A397001 extends EgfSubstitutionArray {

  /** Construct the sequence. */
  public A397001() {
    super(0, 0, 0, new A396996(), n -> Z.ONE);
  }
}
