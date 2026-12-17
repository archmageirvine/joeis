package irvine.oeis.a032;

import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032052 "BGJ" (reversible, element, labeled) transform of 2,2,2,2...
 * @author Sean A. Irvine
 */
public class A032052 extends DistinctElementTransform {

  protected A032052(final IntFunction<Z> input) {
    super(0, Order.REVERSIBLE, true, 0, input);
  }

  /** Construct the sequence. */
  public A032052() {
    this(k -> Z.TWO);
  }
}
