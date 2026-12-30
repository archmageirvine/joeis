package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.a000.A000002;
import irvine.oeis.a013.A013947;
import irvine.oeis.a013.A013948;

/**
 * A306229 Lexicographically earliest sequence of distinct positive terms such that for any n &gt; 0, K(n) &lt;&gt; K(a(n)) (where K denotes the Kolakoski sequence A000002).
 * @author Gregory Morse
 */
public class A306229 extends A000002 {

  private final A013947 mOnes = new A013947();
  private final A013948 mTwos = new A013948();

  @Override
  public Z next() {
    return super.next().isOne() ? mTwos.next() : mOnes.next();
  }
}
