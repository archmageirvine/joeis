package irvine.oeis.a396;

import irvine.math.z.Z;
import irvine.oeis.a214.A214645;
import irvine.oeis.triangle.EgfSubstitutionArray;

/**
 * A396999 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals downwards, where column k is the expansion of e.g.f. exp(F^k(x)), where F(x) is the e.g.f. of A214645.
 * @author Gregory Morse
 */
public class A396999 extends EgfSubstitutionArray {

  /** Construct the sequence. */
  public A396999() {
    super(0, 0, 0, new A214645(), n -> Z.ONE);
  }
}
