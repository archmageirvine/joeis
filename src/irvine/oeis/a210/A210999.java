package irvine.oeis.a210;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A210999 Composite numbers that are in the gap between an odd-indexed prime and an even-indexed prime.
 * @author Gregory Morse
 */
public class A210999 extends FilterSequence {

  /** Construct the sequence. */
  public A210999() {
    super(1, new LambdaSequence(4, Z::valueOf), n -> (!n.isProbablePrime()) && Functions.PRIME_PI.z(n).isOdd());
  }
}
