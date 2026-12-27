package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A154333 Difference between n^3 and the next smaller square.
 * @author Gregory Morse
 */
public class A154333 extends LambdaSequence {

  /** Construct the sequence. */
  public A154333() {
    super(1, n ->
      Z.valueOf(n).pow(3).subtract(Functions.SQRT.z(Z.valueOf(n).pow(3).subtract(1)).square()));
  }
}
