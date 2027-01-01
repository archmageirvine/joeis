package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000073;
import irvine.oeis.triangle.Triangle;

/**
 * A117267 Difference row triangle of A117189.
 * @author Gregory Morse
 */
public class A117267 extends Triangle {

  private final Sequence mA = new A000073().skip(2);

  /** Construct the sequence. */
  public A117267() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? mA.next() : get(n, k - 1).add(get(n - 1, k - 1));
  }
}
