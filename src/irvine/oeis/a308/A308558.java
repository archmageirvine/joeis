package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A308558 Triangle read by rows where T(n,k) is the number of integer partitions of n &gt; 0 into powers of k &gt; 0.
 * @author Gregory Morse
 */
public class A308558 extends Triangle {

  /** Construct the sequence. */
  public A308558() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0 || k == n) {
      return k == 0 ? Z.ONE : Z.TWO;
    }
    // Either remove a one or divide every part by the base.
    final Z prev = get(n - 1, k);
    if ((n + 1) % (k + 1) != 0) {
      return prev;
    }
    final int q = (n + 1) / (k + 1);
    return prev.add(q <= k ? Z.ONE : get(q - 1, k));
  }
}
