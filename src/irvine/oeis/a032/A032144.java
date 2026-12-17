package irvine.oeis.a032;

import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032144 Number of ways to partition n labeled elements into pie slices of different sizes.
 * @author Sean A. Irvine
 */
public class A032144 extends DistinctElementTransform {

  protected A032144(final Distinct distinct, final IntFunction<Z> input) {
    super(0, Order.CYCLIC, true, distinct, 0, input);
  }

  /** Construct the sequence. */
  public A032144() {
    this(Distinct.SIZES, k -> Z.ONE);
  }
}
