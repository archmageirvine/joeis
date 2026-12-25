package irvine.oeis.a239;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A239930 Number of distinct quarter-squares dividing n.
 * @author Gregory Morse
 */
public class A239930 extends LambdaSequence {

  /** Construct the sequence. */
  public A239930() {
    super(1, A239930::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      Z.valueOf(d.isSquare()
      ? 1
      : 0)
      .add(Z.valueOf(Z.valueOf(4)
      .multiply(d)
      .add(Z.ONE).isSquare()
      ? 1
      : 0)));
  }
}
