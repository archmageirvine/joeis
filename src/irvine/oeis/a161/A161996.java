package irvine.oeis.a161;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A161996 A (negated) characteristic function of twin composite odd numbers.
 * @author Gregory Morse
 */
public class A161996 extends LambdaSequence {

  /** Construct the sequence. */
  public A161996() {
    super(1, n ->
      (Z.SIX.multiply(n).subtract(1).isProbablePrime() || Z.SIX.multiply(n)
        .add(1).isProbablePrime()) ? Z.ONE : Z.ZERO);
  }
}
