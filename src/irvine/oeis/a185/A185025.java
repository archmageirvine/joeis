package irvine.oeis.a185;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A185025 Triangular array read by rows: T(n,k) is the number of functions f:{1,2,...,n} -&gt; {1,2,...,n} that have exactly k 2-cycles for n &gt;= 0 and 0 &lt;= k &lt;= floor(n/2).
 * @author Gregory Morse
 */
public class A185025 extends Sequence0 {

  private final int mLength;
  private int mN = -1;
  private int mK = 0;

  protected A185025(final int length) {
    mLength = length;
  }

  /** Construct the sequence. */
  public A185025() {
    this(2);
  }

  @Override
  public Z next() {
    if (++mK * mLength > mN) {
      ++mN;
      mK = 0;
    }
    // Mark j disjoint cycles of the requested length, then invert.
    Z sum = Z.ZERO;
    for (int j = mK; j * mLength <= mN; ++j) {
      final int left = mN - j * mLength;
      final Z choices = Functions.FACTORIAL.z(mN).divide(Functions.FACTORIAL.z(left))
        .divide(Functions.FACTORIAL.z(j)).divide(Z.valueOf(mLength).pow(j));
      sum = sum.signedAdd(((j - mK) & 1) == 0, choices.multiply(Binomial.binomial(j, mK)).multiply(Z.valueOf(mN).pow(left)));
    }
    return sum;
  }
}
