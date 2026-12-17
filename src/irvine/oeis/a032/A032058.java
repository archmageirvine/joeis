package irvine.oeis.a032;

import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032058 "BGK" (reversible, element, unlabeled) transform of 1,1,1,1,...
 * @author Sean A. Irvine
 */
public class A032058 extends DistinctElementTransform {

  protected A032058(final IntFunction<Z> input) {
    super(0, Order.REVERSIBLE, false, 0, input);
  }

  /** Construct the sequence. */
  public A032058() {
    this(k -> Z.ONE);
  }
}
