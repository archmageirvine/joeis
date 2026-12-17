package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.a000.A000045;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A006701 Exponentiation of g.f. for Fibonacci numbers.
 * @author Sean A. Irvine
 */
public class A006701 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A006701() {
    super(new A000045());
    next(); // Omit the constant term.
  }

  @Override
  public Z computeNext() {
    return super.computeNext();
  }
}
