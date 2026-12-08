package irvine.oeis.a248;

import java.util.HashMap;
import java.util.Map;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000961;
import irvine.oeis.a247.A247665;

/**
 * A248918 a(n) = index of (n+1)-th prime power in A247665.
 * @author Gregory Morse
 */
public class A248918 extends AbstractSequence {

  /** Construct the sequence. */
  public A248918() {
    super(1);
  }

  private final Sequence mPowers = new A000961().skip();
  private final Sequence mA = new A247665();
  private final Map<Z, Z> mPositions = new HashMap<>();
  private long mIndex = 0;
  @Override
  public Z next() {
    final Z power = mPowers.next();
    while (!mPositions.containsKey(power)) {
      ++mIndex;
      final Z term = mA.next();
      if (term.compareTo(power) >= 0 && Predicates.PRIME_POWER.is(term)) {
        mPositions.put(term, Z.valueOf(mIndex));
      }
    }
    return mPositions.remove(power);
  }
}
