package irvine.oeis.a032;

import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032209 "DFJ" (bracelet, size, labeled) transform of 2,2,2,2...
 * @author Sean A. Irvine
 */
public class A032209 extends DistinctElementTransform {

  protected A032209(final Distinct distinct, final IntFunction<Z> input) {
    super(0, Order.BRACELET, true, distinct, 0, input);
  }

  /** Construct the sequence. */
  public A032209() {
    this(Distinct.SIZES, k -> Z.TWO);
  }
}
