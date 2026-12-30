package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A368133 a(1,2,3) = 1,2,3; let j = a(n-1), M(n) = Product_{i = 1..n-2} { p a distinct prime: p | a(i), gcd(p, j) = 1 }. For n &gt; 3, a(n) is the least novel multiple of M(n) if M(n) &gt; 1; otherwise a(n) is the least novel multiple of A053669(j), the smallest prime which does not divide j.
 * @author Gregory Morse
 */
public class A368133 extends LeastUnusedMultipleSequence {

  private Z mRad = Z.TWO;

  /** Construct the sequence. */
  public A368133() {
    super(3);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    mRad = mRad.lcm(Functions.RAD.z(j));
    final Z d = mRad.divide(mRad.gcd(j));
    return multiple(d.isOne() ? firstMissingPrime(j) : d);
  }
}
