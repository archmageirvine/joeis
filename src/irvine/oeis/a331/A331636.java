package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a316.A316674;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A331636 Number of nonnegative integer matrices with nonzero rows, total sum n and columns with equal sums.
 * @author Gregory Morse
 */
public class A331636 extends LambdaSequence {

  private static final A316674 ARRAY = new A316674();

  /** Construct the sequence. */
  public A331636() {
    super(1, n -> DivisorAggregate.sum(Z.valueOf(n), d -> ARRAY.a(n / d.longValueExact(), d.longValueExact())));
  }
}
