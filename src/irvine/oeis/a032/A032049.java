package irvine.oeis.a032;

import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032049 "BGJ" (reversible, element, labeled) transform of 1,1,1,1...
 * @author Sean A. Irvine
 */
public class A032049 extends DistinctElementTransform {

  protected A032049(final IntFunction<Z> input) {
    super(0, Order.REVERSIBLE, true, 0, input);
  }

  /** Construct the sequence. */
  public A032049() {
    this(k -> Z.ONE);
  }
}
