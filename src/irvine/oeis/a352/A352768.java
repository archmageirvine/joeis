package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.GreedySharedFactors;

/**
 * A352768 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number that has not appeared that shares a factor with both a(n-2)+a(n-1) and a(n-2)*a(n-1).
 * @author Gregory Morse
 */
public class A352768 extends GreedySharedFactors {

  /** Construct the sequence. */
  public A352768() {
    super(1, 2);
  }

  @Override
  protected Z[] targets(final Z x, final Z y) {
    return new Z[] {x.add(y), x.multiply(y)};
  }
}
