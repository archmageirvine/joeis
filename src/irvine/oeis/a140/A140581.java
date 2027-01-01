package irvine.oeis.a140;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.triangle.Triangle;

/**
 * A140581 Triangle read by rows: T(n,k) = A140254(n/k) if k divides n, T(n,k) = 0 otherwise.
 * @author Gregory Morse
 */
public class A140581 extends Triangle {

  private final DirectSequence mA = DirectSequence.create(1, new A140254());

  /** Construct the sequence. */
  public A140581() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return (n + 1) % (k + 1) == 0 ? mA.a((n + 1) / (k + 1)) : Z.ZERO;
  }
}
