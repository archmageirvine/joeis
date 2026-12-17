package irvine.oeis.a032;

import java.util.function.IntUnaryOperator;

import irvine.oeis.transform.DistinctSizeTransform;

/**
 * A032005 "AFK" (ordered, size, unlabeled) transform of 2,2,2,2,...
 * @author Sean A. Irvine
 */
public class A032005 extends DistinctSizeTransform {

  protected A032005(final Order order, final IntUnaryOperator colors) {
    super(order, colors);
  }

  /** Construct the sequence. */
  public A032005() {
    this(Order.LINEAR, k -> 2);
  }
}
