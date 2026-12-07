package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.math.function.PrimorialResidues;
import irvine.oeis.triangle.PrimorialRowSequence;

/**
 * A391934 Irregular triangle T(n, k) = Sum_{i=1..1+n} (A003415(k) mod prime(i))*A002110(i-1), with n &gt;= 0, and 0 &lt;= k &lt; A002110(n), read by rows.
 * @author Gregory Morse
 */
public class A391934 extends PrimorialRowSequence {

  /** Construct the sequence. */
  public A391934() {
    super((n, k) -> PrimorialResidues.encode(n + 1, Functions.ARD.z(k)));
  }
}
