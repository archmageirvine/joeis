package irvine.oeis.a032;

import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032312 "EGJ" (unordered, element, labeled) transform of 2,2,2,2...
 * @author Sean A. Irvine
 */
public class A032312 extends DistinctElementTransform {

  protected A032312(final IntFunction<Z> input) {
    super(0, Order.UNORDERED, true, Distinct.ELEMENTS, 0, input);
  }

  /** Construct the sequence. */
  public A032312() {
    this(k -> Z.TWO);
  }
}
