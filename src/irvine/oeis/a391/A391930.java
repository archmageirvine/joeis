package irvine.oeis.a391;

import irvine.math.function.PrimorialResidues;
import irvine.oeis.triangle.PrimorialRowSequence;

/**
 * A391930 Irregular triangle T(n, k) = Sum_{i=1..n} (k mod prime(i))*A002110(i-1), with n &gt;= 0, and 0 &lt;= k &lt; A002110(n), read by rows. Here A002110(n) is the n-th primorial number.
 * @author Gregory Morse
 */
public class A391930 extends PrimorialRowSequence {

  /** Construct the sequence. */
  public A391930() {
    super(PrimorialResidues::encode);
  }
}
