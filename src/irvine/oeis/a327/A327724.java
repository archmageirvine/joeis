package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327724 Product of A003059 and A071797.
 * @author Gregory Morse
 */
public class A327724 extends LambdaSequence {

  /** Construct the sequence. */
  public A327724() {
    super(1, n ->
      Functions.SQRT.z(Z.valueOf(n).subtract(1)).add(1).multiply(Z.valueOf(n)
        .subtract(Functions.SQRT.z(Z.valueOf(n).subtract(1)).square())));
  }
}
