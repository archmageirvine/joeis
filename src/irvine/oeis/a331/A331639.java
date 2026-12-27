package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A331639 Number of binary matrices with nonzero rows, a total of n ones and distinct columns each with the same number of ones and columns in decreasing lexicographic order.
 * @author Gregory Morse
 */
public class A331639 extends LambdaSequence {

  private static final A331277 ARRAY = new A331277();

  /** Construct the sequence. */
  public A331639() {
    super(1, n -> DivisorAggregate.sum(Z.valueOf(n), d -> ARRAY.a(n / d.longValueExact(), d.longValueExact())));
  }
}
