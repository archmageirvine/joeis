package irvine.oeis.a032;

import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032000 "AFJ" (ordered, size, labeled) transform of 2,2,2,2,...
 * @author Sean A. Irvine
 */
public class A032000 extends DistinctElementTransform {

  protected A032000(final Order order, final Distinct distinct, final IntFunction<Z> input) {
    super(0, order, true, distinct, 0, input);
  }

  /** Construct the sequence. */
  public A032000() {
    this(Order.LINEAR, Distinct.SIZES, k -> Z.TWO);
  }
}
