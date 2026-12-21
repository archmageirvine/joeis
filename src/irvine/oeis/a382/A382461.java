package irvine.oeis.a382;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A382461 a(n) is the smallest number whose sum of digits is 2^n.
 * @author Gregory Morse
 */
public class A382461 extends LambdaSequence {

  /** Construct the sequence. */
  public A382461() {
    super(0, n ->
      Z.valueOf(10).pow(new Q(Z.ONE.shiftLeft(n), 9).floor()).multiply(Z.ONE.shiftLeft(n).add(1)
        .subtract(new Q(Z.ONE.shiftLeft(n), 9).floor().multiply(9))).subtract(1));
  }
}
