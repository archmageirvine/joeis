package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032003 "AFJ" (ordered, size, labeled) transform of 1,3,5,7,...
 * @author Sean A. Irvine
 */
public class A032003 extends A032000 {

  protected A032003(final Order order) {
    super(order, Distinct.SIZES, k -> Z.valueOf(2L * k - 1));
  }

  /** Construct the sequence. */
  public A032003() {
    this(Order.LINEAR);
  }
}
