package irvine.oeis.a145;

import irvine.math.z.Z;
import irvine.oeis.a119.A119258;
import irvine.oeis.triangle.Triangle;

/**
 * A145661 Triangle T(n,k) = (-1)^k * A119258(n,k) read by rows, 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A145661 extends Triangle {

  private final A119258 mA = new A119258();

  /** Construct the sequence. */
  public A145661() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return (k & 1) == 0 ? mA.next() : mA.next().negate();
  }
}
