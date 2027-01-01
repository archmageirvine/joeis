package irvine.oeis.a380;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A380440 a(n) = 1 if n has no squarefree divisor d such that d^2 &gt; n, otherwise 0.
 * @author Gregory Morse
 */
public class A380440 extends LambdaSequence {

  /** Construct the sequence. */
  public A380440() {
    super(1, n -> Functions.RAD.z(n).square().compareTo(n) > 0 ? Z.ZERO : Z.ONE);
  }
}
