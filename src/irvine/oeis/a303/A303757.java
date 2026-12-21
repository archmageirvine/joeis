package irvine.oeis.a303;

import irvine.math.function.Functions;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.HashMap;
import java.util.Map;

/**
 * A303757 a(1) = 1 and for n &gt; 1, a(n) = number of values of k, 2 &lt;= k &lt;= n, with A000010(k) = A000010(n), where A000010 is Euler totient function phi.
 * @author Gregory Morse
 */
public class A303757 extends Sequence1 {

  /** Construct the sequence. */
  public A303757() {
    super();
  }

  private final Map<Z, Long> mCounts = new HashMap<>();
  private long mN = 0;

  @Override
  public Z next() {
    return ++mN == 1 ? Z.ONE : Z.valueOf(mCounts.merge(Functions.PHI.z(mN), 1L, Long::sum));
  }
}
