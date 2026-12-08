package irvine.oeis.a181;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A181391 Van Eck's sequence: For n &gt;= 1, if there exists an m &lt; n such that a(m) = a(n), take the largest such m and set a(n+1) = n-m; otherwise a(n+1) = 0. Start with a(1)=0.
 * take the largest such m and set a(n+1) = n-m; otherwise a(n+1) = 0. Start with a(1)=0.
 * @author Gregory Morse
 */
public class A181391 extends Sequence1 {

  private final Map<Z, Z> mLast = new HashMap<>();
  private final Z mNew;
  private Z mN = Z.ZERO;
  private Z mTerm;

  /** Construct the sequence. */
  public A181391() {
    this(0, 0);
  }

  /**
   * Construct the sequence for a different starting term or first-occurrence response.
   * @param start starting term
   * @param newValue response to a new value
   */
  protected A181391(final long start, final long newValue) {
    mTerm = Z.valueOf(start);
    mNew = Z.valueOf(newValue);
  }

  @Override
  public Z next() {
    final Z result = mTerm;
    mN = mN.add(1);
    final Z previous = mLast.put(result, mN);
    mTerm = previous == null ? mNew : mN.subtract(previous);
    return result;
  }
}
