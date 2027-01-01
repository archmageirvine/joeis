package irvine.oeis.a341;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A341591 Number of superior prime divisors of n.
 * @author Gregory Morse
 */
public class A341591 extends LambdaSequence {

  /** Construct the sequence. */
  public A341591() {
    super(1, n -> n > 1 && Functions.GPF.z(n).square().compareTo(Z.valueOf(n)) >= 0 ? Z.ONE : Z.ZERO);
  }
}
