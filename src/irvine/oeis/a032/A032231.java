package irvine.oeis.a032;

import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032231 "DGK" (bracelet, element, unlabeled) transform of 2,2,2,2,...
 * @author Sean A. Irvine
 */
public class A032231 extends DistinctElementTransform {

  protected A032231(final IntFunction<Z> input) {
    super(0, Order.BRACELET, false, Distinct.ELEMENTS, 0, input);
  }

  /** Construct the sequence. */
  public A032231() {
    this(k -> Z.TWO);
  }
}
