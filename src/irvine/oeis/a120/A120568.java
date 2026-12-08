package irvine.oeis.a120;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A120568 Triangle, read by rows, where the k-th column equals the k-th self-composition of column 1 (A120567) for k&gt;=0, such that row sums equal column 1.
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
