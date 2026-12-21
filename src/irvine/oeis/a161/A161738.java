package irvine.oeis.a161;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A161738 Sequence related to the column sums of the BG2 matrix.
 * @author Gregory Morse
 */
public class A161738 extends LambdaSequence {

  /** Construct the sequence. */
  public A161738() {
    super(1, n ->
      Integers.SINGLETON.product(0, new Q(n, 2).subtract(1).floor().longValueExact(), k -> Z.TWO
        .multiply(n).subtract(3).subtract(Z.TWO.multiply(k))));
  }
}
