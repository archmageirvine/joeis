package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A331395 Number of nonnegative integer matrices with total sum n, nonzero rows and distinct columns each with the same sum with columns in decreasing lexicographic order.
 * @author Gregory Morse
 */
public class A331395 extends LambdaSequence {

  private static final A331278 ARRAY = new A331278();

  /** Construct the sequence. */
  public A331395() {
    super(1, n -> DivisorAggregate.sum(Z.valueOf(n), d -> ARRAY.a(n / d.longValueExact(), d.longValueExact())));
  }
}
