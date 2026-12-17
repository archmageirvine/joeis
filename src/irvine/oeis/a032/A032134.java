package irvine.oeis.a032;

import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032134 "CFJ" (necklace, size, labeled) transform of 2,2,2,2...
 * @author Sean A. Irvine
 */
public class A032134 extends DistinctElementTransform {

  protected A032134(final IntFunction<Z> input) {
    super(0, Order.CYCLIC, true, Distinct.SIZES, 0, input);
  }

  /** Construct the sequence. */
  public A032134() {
    this(k -> Z.TWO);
  }
}
