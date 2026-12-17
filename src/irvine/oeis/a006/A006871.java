package irvine.oeis.a006;

import irvine.math.z.Z;
import irvine.oeis.a000.A000081;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A006871 Exponentiation of g.f. for rooted trees.
 * @author Sean A. Irvine
 */
public class A006871 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A006871() {
    super(new A000081().skip());
    next(); // Omit the constant term.
  }

  @Override
  public Z computeNext() {
    return super.computeNext();
  }
}
