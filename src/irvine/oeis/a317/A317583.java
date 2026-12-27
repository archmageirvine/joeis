package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a331.A331315;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A317583 Number of multiset partitions of normal multisets of size n such that all blocks have the same size.
 * @author Gregory Morse
 */
public class A317583 extends LambdaSequence {

  private static final A331315 ARRAY = new A331315();

  /** Construct the sequence. */
  public A317583() {
    super(1, n -> DivisorAggregate.sum(Z.valueOf(n), d -> ARRAY.a(n / d.longValueExact(), d.longValueExact())));
  }
}
