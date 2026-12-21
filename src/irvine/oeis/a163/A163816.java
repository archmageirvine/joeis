package irvine.oeis.a163;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A163816 Integers with exactly 100 divisors.
 * @author Gregory Morse
 */
public class A163816 extends FilterSequence {

  /** Construct the sequence. */
  public A163816() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(0, n).equals(Z.valueOf(100)));
  }
}
