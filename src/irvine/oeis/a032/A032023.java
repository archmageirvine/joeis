package irvine.oeis.a032;

import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032023 "AGK" (ordered, elements, unlabeled) transform of 2,2,2,2...
 * @author Sean A. Irvine
 */
public class A032023 extends DistinctElementTransform {

  protected A032023(final IntFunction<Z> input) {
    super(1, Order.LINEAR, false, 0, input);
  }

  /** Construct the sequence. */
  public A032023() {
    this(k -> Z.TWO);
  }
}
