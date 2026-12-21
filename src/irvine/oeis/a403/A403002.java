package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a244.A244963;
import irvine.oeis.a399.A399586;

/**
 * A403002 Sum of the numbers k &lt; n not dividing n such that n/gcd(n,k) is divisible by a square &gt; 1.
 * @author Gregory Morse
 */
public class A403002 extends LambdaSequence {

  /** Construct the sequence. */
  public A403002() {
    this(DirectSequence.forceCreate(1, new A244963()), DirectSequence.create(new A399586()));
  }

  private A403002(final DirectSequence a244963, final DirectSequence a399586) {
    super(1, n -> a399586.a(Z.valueOf(n)).subtract(a244963.a(Z.valueOf(n))));
  }
}
