package irvine.oeis.a032;

import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032061 "BGK" (reversible, element, unlabeled) transform of 2,2,2,2,...
 * @author Sean A. Irvine
 */
public class A032061 extends DistinctElementTransform {

  protected A032061(final IntFunction<Z> input) {
    super(0, Order.REVERSIBLE, false, 0, input);
  }

  /** Construct the sequence. */
  public A032061() {
    this(k -> Z.TWO);
  }
}
