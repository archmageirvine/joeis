package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a330.A330942;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A331638 Number of binary matrices with nonzero rows, a total of n ones and each column with the same number of ones and columns in nonincreasing lexicographic order.
 * @author Gregory Morse
 */
public class A331638 extends LambdaSequence {

  private static final A330942 ARRAY = new A330942();

  /** Construct the sequence. */
  public A331638() {
    super(1, n -> DivisorAggregate.sum(Z.valueOf(n), d -> ARRAY.a(n / d.longValueExact(), d.longValueExact())));
  }
}
