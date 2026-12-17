package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.GreedySharedFactors;

/**
 * A353006 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number that has not appeared that shares a factor with (a(n-1) + a(n-2))*|a(n-1) - a(n-2)|.
 * @author Gregory Morse
 */
public class A353006 extends GreedySharedFactors {

  /** Construct the sequence. */
  public A353006() {
    super(1, 2);
  }

  @Override
  protected Z[] targets(final Z x, final Z y) {
    return new Z[] {x.add(y).multiply(x.subtract(y).abs())};
  }
}
