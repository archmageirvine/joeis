package irvine.oeis.a092;

import irvine.math.z.Z;
import irvine.oeis.PrimeSquareDifferences;
import java.util.HashMap;
import java.util.Map;

/**
 * A092204 Least number that can be expressed as the difference of the squares of primes in exactly n distinct ways.
 * @author Gregory Morse
 */
public class A092204 extends PrimeSquareDifferences {

  private final Map<Integer, Long> mFirst = new HashMap<>();
  private int mN = 0;

  /** Construct the sequence. */
  public A092204() {
    super(false, count -> count);
  }

  @Override
  public Z next() {
    ++mN;
    while (!mFirst.containsKey(mN)) {
      final int count = nextCount();
      if (count >= mN) {
        mFirst.putIfAbsent(count, current());
      }
    }
    return Z.valueOf(mFirst.remove(mN));
  }
}
