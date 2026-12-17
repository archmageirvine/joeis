package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.a000.A000129;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A006669 Exponentiation of g.f. for Pell numbers.
 * @author Sean A. Irvine
 */
public class A006669 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A006669() {
    super(new A000129());
    next(); // Omit the constant term.
  }

  @Override
  public Z computeNext() {
    return super.computeNext();
  }
}
