package irvine.oeis.a355;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a090.A090252;
import irvine.oeis.memory.MemorySequence;

/**
 * A355176 a(n) is the smallest index k such that prime(n) divides both A090252(k) and A090252(2*k+1).
 * @author Gregory Morse
 */
public class A355176 extends AbstractSequence {

  /** Construct the sequence. */
  public A355176() {
    super(1);
  }

  private final Sequence mPrimes = new A000040();
  private final MemorySequence mA = MemorySequence.cachedSequence(new A090252());
  private final Map<Z, Z> mPositions = new HashMap<>();
  private long mK = 0;
  @Override
  public Z next() {
    final Z p = mPrimes.next();
    while (!mPositions.containsKey(p)) {
      final long k = ++mK;
      final Z gcd = mA.a(k - 1).gcd(mA.a(2 * k));
      for (final Z q : Jaguar.factor(gcd).toZArray()) {
        if (q.compareTo(p) >= 0) {
          mPositions.putIfAbsent(q, Z.valueOf(k));
        }
      }
    }
    return mPositions.remove(p);
  }
}
