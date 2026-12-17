package irvine.oeis.a032;

import java.util.function.IntUnaryOperator;

import irvine.oeis.transform.DistinctSizeTransform;

/**
 * A032214 "DFK" (bracelet, size, unlabeled) transform of 2,2,2,2...
 * @author Sean A. Irvine
 */
public class A032214 extends DistinctSizeTransform {

  protected A032214(final Order order, final IntUnaryOperator colors) {
    super(order, colors);
  }

  /** Construct the sequence. */
  public A032214() {
    this(Order.BRACELET, k -> 2);
  }
}
