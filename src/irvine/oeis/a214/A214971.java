package irvine.oeis.a214;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A214971 Integers k for which the base-phi representation of k includes 1.
 * @author Gregory Morse
 */
public class A214971 extends LambdaSequence {

  /** Construct the sequence. */
  public A214971() {
    super(1, n ->
      Z.ONE.shiftLeft(1).multiply(n).subtract(1).add(new Q(Z.valueOf(n).subtract(1)
        .add(Functions.SQRT.z(Z.valueOf(n).subtract(1).square().multiply(5))), Z.ONE.shiftLeft(1)).floor()));
  }
}
