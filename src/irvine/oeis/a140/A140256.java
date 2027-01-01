package irvine.oeis.a140;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a014.A014963;
import irvine.oeis.triangle.Triangle;

/**
 * A140256 Triangle read by columns: Column k is A014963 aerated with groups of (k-1) zeros.
 * @author Gregory Morse
 */
public class A140256 extends Triangle {

  private final DirectSequence mA = DirectSequence.create(new A014963());

  /** Construct the sequence. */
  public A140256() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return (n + 1) % (k + 1) == 0 ? mA.a((n + 1) / (k + 1)) : Z.ZERO;
  }
}
