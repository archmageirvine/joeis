package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.oeis.CachedSequence;
import irvine.oeis.a302.A302042;

/**
 * A326139 a(n) = gcd(A032742(n), A302042(n)).
 * @author Gregory Morse
 */
public class A326139 extends CachedSequence {

  /** Construct the sequence. */
  public A326139() {
    this(new A302042());
  }

  private A326139(final A302042 discard) {
    super(1, n -> n.divide(Functions.LPF.z(n)).gcd(discard.a(n)));
  }
}
