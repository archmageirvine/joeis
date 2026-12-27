package irvine.oeis.a215;

import irvine.math.z.Z;
import irvine.oeis.a214.A214398;
import irvine.oeis.transform.SimpleTransformSequence;
import irvine.oeis.triangle.Inverse;

/**
 * A215241 Unsigned matrix inverse of triangle A214398, as a triangle read by rows n &gt;= 1.
 * @author Gregory Morse
 */
public class A215241 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A215241() {
    super(1, new Inverse(1, new A214398()), Z::abs);
  }
}
