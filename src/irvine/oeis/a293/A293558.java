package irvine.oeis.a293;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a005.A005867;
import irvine.oeis.triangle.Triangle;

/**
 * A293558 Triangle T(n,k) read by rows: T(n,k) = A005867(k-1)*A002110(n)/A002110(k).
 * @author Gregory Morse
 */
public class A293558 extends Triangle {

  private final DirectSequence mA = DirectSequence.create(new A005867());

  /** Construct the sequence. */
  public A293558() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mA.a(k).multiply(Functions.PRIMORIAL_COUNT.z(n + 1)).divide(Functions.PRIMORIAL_COUNT.z(k + 1));
  }
}
