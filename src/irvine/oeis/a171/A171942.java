package irvine.oeis.a171;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A171942 Forward van Eck transform of A000120.
 * @author Gregory Morse
 */
public class A171942 extends LambdaSequence {

  /** Construct the sequence. */
  public A171942() {
    super(1, n -> n == 1 ? Z.ZERO : Functions.SWIZZLE.z(n - 1).subtract(n - 1));
  }
}
