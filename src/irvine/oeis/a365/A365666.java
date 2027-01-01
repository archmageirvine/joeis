package irvine.oeis.a365;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A365666 Expansion of Sum_{0&lt;i&lt;j&lt;k&lt;l} q^(2*(i+j+k+l)-4)/( (1-q^(2*i-1))*(1-q^(2*j-1))*(1-q^(2*k-1))*(1-q^(2*l-1)) )^2.
 * @author Gregory Morse
 */
public class A365666 extends AbstractSequence {

  private final int mK;
  private int mN;

  protected A365666(final int k) {
    super(k * k);
    mK = k;
    mN = getOffset() - 1;
  }

  /** Construct the sequence. */
  public A365666() {
    this(4);
  }

  @Override
  public Z next() {
    final int n = ++mN;
    final Z[][] counts = new Z[mK + 1][n + 1];
    for (final Z[] row : counts) {
      Arrays.fill(row, Z.ZERO);
    }
    counts[0][0] = Z.ONE;
    for (int p = 1; p <= n; p += 2) {
      // Choosing r copies of a new odd part allows r choices of a marked copy.
      for (int k = mK; k > 0; --k) {
        for (int i = 0; i < p; ++i) {
          Z sum = Z.ZERO;
          Z marked = Z.ZERO;
          for (int j = i + p; j <= n; j += p) {
            sum = sum.add(counts[k - 1][j - p]);
            marked = marked.add(sum);
            counts[k][j] = counts[k][j].add(marked);
          }
        }
      }
    }
    return counts[mK][n];
  }
}
