package irvine.oeis.a120;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A120568 Triangle of shifted self-compositions of the g.f. of A120567.
 * @author Gregory Morse
 */
public class A120568 extends Triangle {

  private final A120567 mA = new A120567();

  /** Construct the sequence. */
  public A120568() {
    super(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mA.shiftedCoefficient(n + 1, k);
  }
}
