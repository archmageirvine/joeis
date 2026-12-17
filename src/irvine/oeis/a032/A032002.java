package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032002 "AFJ" (ordered, size, labeled) transform of 1,2,3,4,...
 * @author Sean A. Irvine
 */
public class A032002 extends A032000 {

  protected A032002(final Order order) {
    super(order, Distinct.SIZES, Z::valueOf);
  }

  /** Construct the sequence. */
  public A032002() {
    this(Order.LINEAR);
  }
}
