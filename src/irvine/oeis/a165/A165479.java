package irvine.oeis.a165;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165479 a(n) = least i in range [A165478(n),A165478(n+1)] for which abs(A165477(i)) gets the maximum value in that range.
 * @author Gregory Morse
 */
public class A165479 extends LambdaSequence {

  /** Construct the sequence. */
  public A165479() {
    super(0, n ->
      Z.TWO.multiply(n).add(1).multiply(43690).subtract(new Q(n, 2).floor().multiply(43689)));
  }
}
