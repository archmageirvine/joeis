package irvine.oeis.a091;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A091674 Numerator Q of probability P = Q(n)/365^(n-1) that two or more out of n people share the same birthday.
 * @author Gregory Morse
 */
public class A091674 extends LambdaSequence {

  /** Construct the sequence. */
  public A091674() {
    super(2, n ->
      Z.valueOf(365).pow(Z.valueOf(n).subtract(1)).subtract(Integers.SINGLETON.product(1, Z.valueOf(n)
        .subtract(1).longValueExact(), i -> Z.valueOf(365).subtract(i))));
  }
}
