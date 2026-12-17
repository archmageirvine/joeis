package irvine.oeis.a006;

import irvine.oeis.a000.A000055;
import irvine.oeis.transform.EgfExponentialTransform;

/**
 * A006790 Exponentiation of e.g.f. for trees A000055(n-1).
 * @author Sean A. Irvine
 */
public class A006790 extends EgfExponentialTransform {

  /** Construct the sequence. */
  public A006790() {
    super(new A000055());
    next(); // Omit the constant term.
  }
}
