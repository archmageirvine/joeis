package irvine.oeis.a218;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A218103 Number of transitive reflexive early confluent binary relations R on n+3 labeled elements with max_{x}(|{y : xRy}|) = n.
 * @author Gregory Morse
 */
public class A218103 extends Sequence0 {

  private final int mExtra;
  private int mN = -1;
  private final List<Z[]> mAll = new ArrayList<>();
  private final List<Z[]> mConnected = new ArrayList<>();

  protected A218103(final int extra) {
    mExtra = extra;
    mAll.add(new Z[] {Z.ONE});
    mConnected.add(new Z[] {Z.ZERO});
  }

  /** Construct the sequence. */
  public A218103() {
    this(3);
  }

  private void step() {
    final int n = mAll.size();
    // Column d bounds the image size by n-d. Only the first extra+2
    // diagonals of A135302 are needed, since the bound saturates at n.
    final Z[] all = new Z[Math.min(n, mExtra + 1) + 1];
    final Z[] connected = new Z[all.length];
    mConnected.add(connected);
    for (int d = 0; d < all.length; ++d) {
      // F(k) = exp(G(k)), G(k) = sum x^j F(k-j)/j!, for 1 <= j <= k.
      Z g = Z.ZERO;
      Z bin = Z.ONE;
      for (int j = 1; j <= n - d; ++j) {
        bin = bin.multiply(n - j + 1).divide(j);
        g = g.add(bin.multiply(mAll.get(n - j)[d]));
      }
      connected[d] = g;
      Z f = Z.ZERO;
      bin = Z.ONE;
      for (int j = 1; j <= n; ++j) {
        f = f.add(bin.multiply(mConnected.get(j)[Math.max(0, d - n + j)]).multiply(mAll.get(n - j)[Math.max(0, d - j)]));
        bin = bin.multiply(n - j).divide(j);
      }
      all[d] = f;
    }
    mAll.add(all);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    final int n = mN + mExtra;
    while (mAll.size() <= n) {
      step();
    }
    final Z[] row = mAll.get(n);
    return row[mExtra].subtract(row[mExtra + 1]);
  }
}
