package irvine.oeis.a135;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A135880 Triangle P, read by rows, where column k of P^2 equals column 0 of P^(2k+2) such that column 0 of P^2 equals column 0 of P shift one place left, with P(0,0)=1.
 * @author Gregory Morse
 */
public class A135880 extends Triangle {

  private final List<Z[]> mP = new ArrayList<>();
  private final List<Z[]> mSquare = new ArrayList<>();

  /** Construct the sequence. */
  public A135880() {
    hasRAM(true);
    mP.add(new Z[] {Z.ONE});
    mSquare.add(new Z[] {Z.ONE});
  }

  private void appendRow(final int n) {
    // Let D=diag(1,P) and S shift down by one row. The identities
    // P^-1 R=D and P R^-1 P=I+S P^2 give P=(I+S P^2)D.
    final Z[] previous = mSquare.get(n - 1);
    final Z[] row = new Z[n + 1];
    row[0] = previous[0];
    for (int k = 1; k <= n; ++k) {
      Z z = mP.get(n - 1)[k - 1];
      for (int j = k; j < n; ++j) {
        z = z.add(previous[j].multiply(mP.get(j - 1)[k - 1]));
      }
      row[k] = z;
    }
    mP.add(row);
    final Z[] square = new Z[n + 1];
    for (int k = 0; k <= n; ++k) {
      Z z = Z.ZERO;
      for (int j = k; j <= n; ++j) {
        z = z.add(row[j].multiply(mP.get(j)[k]));
      }
      square[k] = z;
    }
    mSquare.add(square);
  }

  @Override
  protected Z compute(final int n, final int k) {
    while (mP.size() <= n) {
      appendRow(mP.size());
    }
    return mP.get(n)[k];
  }
}
