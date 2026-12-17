package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A209727 T(n,k) = 1/4 the number of (n+1) X (k+1) 0..2 arrays with every 2 X 2 subblock having distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A209727 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A209727() {
    super(1, 1, 1, -1);
    hasRAM(true);
  }

  // Each block has exactly one 1, and its three other cells alternate
  // between 0 and 2 along the edges. These L shapes are connected across
  // shared edges, giving two colorings for each mask of ones.
  private Z masks(final int n) {
    return Z.ONE.shiftLeft(n / 2).add(Z.ONE.shiftLeft((n + 1) / 2));
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    // As in A209382, alternate rows or alternate columns contain ones,
    // with an independent choice of phase per active line. Four masks overlap.
    return masks(n + 1).add(masks(k + 1)).subtract(4).divide2();
  }
}
