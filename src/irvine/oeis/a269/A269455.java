package irvine.oeis.a269;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A269455 Number of Type I (singly-even) self-dual binary codes of length 2n.
 * @author Gregory Morse
 */
public class A269455 extends LambdaSequence {

  /** Construct the sequence. */
  public A269455() {
    super(1, n ->
      Z.TWO.multiply(n).mod(Z.EIGHT).equals(Z.ZERO) ? Integers.SINGLETON.product(1, Z.valueOf(n)
        .subtract(1).longValueExact(), i -> Z.ONE.shiftLeft(i).add(1))
        .subtract(Integers.SINGLETON.product(0, Z.valueOf(n).subtract(2).longValueExact(),
        i -> Z.ONE.shiftLeft(i).add(1))) : Integers.SINGLETON.product(1, Z.valueOf(n)
        .subtract(1).longValueExact(), i -> Z.ONE.shiftLeft(i).add(1)));
  }
}
