package irvine.oeis.a032;

import irvine.math.z.Z;

/**
 * A032001 "AFJ" (ordered, size, labeled) transform of 2,1,1,1,...
 * @author Sean A. Irvine
 */
public class A032001 extends A032000 {

  protected A032001(final Order order) {
    super(order, Distinct.SIZES, k -> k == 1 ? Z.TWO : Z.ONE);
  }

  /** Construct the sequence. */
  public A032001() {
    this(Order.LINEAR);
  }
}
