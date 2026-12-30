package irvine.oeis.a109;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A109852 a(1)=1; a(2) = 2; for n &gt;= 1 and 1 &lt;= k &lt; 2^n, a(2^n+k) is the least multiple of a(2^n-k) not included earlier and a(2^n) is the least number not included earlier.
 * @author Gregory Morse
 */
public class A109852 extends LeastUnusedMultipleSequence {

  private final List<Z> mTerms = new ArrayList<>();

  /** Construct the sequence. */
  public A109852() {
    super(1);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    mTerms.add(j);
    final int n = mTerms.size() + 1;
    return multiple(Integer.bitCount(n) == 1 ? Z.ONE : mTerms.get(2 * Integer.highestOneBit(n) - n - 1));
  }
}
