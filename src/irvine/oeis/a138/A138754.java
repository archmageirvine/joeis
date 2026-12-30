package irvine.oeis.a138;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A138754 a(n) = PrimePi(A138751(n)) - a variation of the Collatz (3n+1) map.
 * @author Gregory Morse
 */
public class A138754 extends LambdaSequence {

  /** Construct the sequence. */
  public A138754() {
    this(new A138751());
  }

  private A138754(final A138751 source) {
    super(1, n -> Functions.PRIME_PI.z(source.a(n.longValue())));
  }
}
