package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A338242 a(n) = -A338241(2*n) for any n &gt;= 0.
 * @author Gregory Morse
 */
public class A338242 extends AffineSubsequence {

  /** Construct the sequence. */
  public A338242() {
    super(0, new A338241(), 2, 0);
  }

  @Override
  public Z next() {
    return super.next().negate();
  }
}
