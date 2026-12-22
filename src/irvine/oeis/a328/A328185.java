package irvine.oeis.a328;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328185 Numerators associated with A328184.
 * @author Gregory Morse
 */
public class A328185 extends LambdaSequence {

  /** Construct the sequence. */
  public A328185() {
    super(3, n ->
      new Q(Z.valueOf(n).subtract(1).multiply(2).subtract(Z.valueOf(n).mod(Z.TWO)), Z.FOUR
        .multiply(n)).num());
  }
}
