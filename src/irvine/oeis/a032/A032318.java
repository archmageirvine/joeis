package irvine.oeis.a032;

import irvine.math.z.Z;
import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032318 Shifts left under "EGJ" (unordered, element, labeled) transform.
 * @author Sean A. Irvine
 */
public class A032318 extends DistinctElementTransform {

  protected A032318(final int shift) {
    super(1, Order.UNORDERED, true, Distinct.ELEMENTS, shift, null);
  }

  @Override
  protected Z initial() {
    return Z.TWO;
  }

  /** Construct the sequence. */
  public A032318() {
    this(1);
  }
}
