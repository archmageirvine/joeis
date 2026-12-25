package irvine.oeis.a235;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A235526 G.f. satisfies: A(x) = Sum_{n&gt;=0} [A(x)^n (mod 3)]*x^n.
 * @author Gregory Morse
 */
public class A235526 extends Sequence0 {

  private final ArrayList<byte[]> mPowers = new ArrayList<>();
  private final ArrayList<Byte> mResidues = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mPowers.size();
    // Row n stores [x^(n-k)] A(x)^k modulo 3, for k=0,...,n.
    final byte[] row = new byte[n + 1];
    if (n == 0) {
      row[0] = 1;
    }
    int total = row[0];
    for (int k = 1; k <= n; ++k) {
      int coefficient = 0;
      for (int j = 0; j <= n - k; ++j) {
        coefficient += mResidues.get(j) * mPowers.get(n - j - 1)[k - 1];
      }
      row[k] = (byte) (coefficient % 3);
      total += row[k];
    }
    mPowers.add(row);
    mResidues.add((byte) (total % 3));
    return Z.valueOf(total);
  }
}
