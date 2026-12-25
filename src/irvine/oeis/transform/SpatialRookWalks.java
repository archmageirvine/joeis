package irvine.oeis.transform;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Rook walks with axial and equal diagonal jumps in three dimensions.
 * @author Gregory Morse
 */
public class SpatialRookWalks extends Sequence0 {

  private static final Cell ZERO = new Cell(Z.ZERO, Z.ZERO, Z.ZERO, Z.ZERO, Z.ZERO);
  private int mN = -1;
  private Cell[][] mLayer;

  private static final class Cell {
    private final Z mValue;
    private final Z mA;
    private final Z mB;
    private final Z mC;
    private final Z mD;

    private Cell(final Z value, final Z a, final Z b, final Z c, final Z d) {
      mValue = value;
      mA = a;
      mB = b;
      mC = c;
      mD = d;
    }
  }

  @Override
  public Z next() {
    ++mN;
    // Sort the coordinates and retain just the layers of maximum n and n-1.
    // Directional prefix sums account for all positive jump lengths.
    final Cell[][] layer = new Cell[mN + 1][mN + 1];
    for (int a = 0; a <= mN; ++a) {
      for (int b = a; b <= mN; ++b) {
        final Cell x = a == 0 ? ZERO : layer[a - 1][b];
        final Cell y = b == 0 ? ZERO : b == a ? x : layer[a][b - 1];
        final Cell z = mN == 0 ? ZERO : b == mN ? y : mLayer[a][b];
        final Cell d = a == 0 ? ZERO : mLayer[a - 1][b - 1];
        final Z ax = x.mValue.add(x.mA);
        final Z by = b == a ? ax : y.mValue.add(y.mB);
        final Z cz = b == mN ? by : z.mValue.add(z.mC);
        final Z dt = d.mValue.add(d.mD);
        layer[a][b] = new Cell(mN == 0 ? Z.ONE : ax.add(by).add(cz).add(dt), ax, by, cz, dt);
      }
    }
    mLayer = layer;
    return layer[mN][mN].mValue;
  }
}
