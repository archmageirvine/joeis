package irvine.oeis.a210;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A210998 Composite numbers that are in the gap between an even-indexed prime and an odd-indexed prime.
 * @author Gregory Morse
 */
public class A210998 extends FilterSequence {

  /** Construct the sequence. */
  public A210998() {
    super(1, new LambdaSequence(4, Z::valueOf), n -> (!n.isProbablePrime()) && Functions.PRIME_PI.z(n).isEven());
  }
}
