package irvine.oeis.a322;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A322386 Numbers whose prime indices are not prime and already belong to the sequence.
 * @author Gregory Morse
 */
public class A322386 extends Sequence1 {

  private final Set<Z> mSeen = new HashSet<>();
  private long mN = 0;

  private boolean accept(final long n) {
    for (final Z p : Jaguar.factor(n).toZArray()) {
      if (!mSeen.contains(Functions.PRIME_PI.z(p))) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    while (!accept(++mN)) {
      // Search
    }
    final Z n = Z.valueOf(mN);
    if (!n.isProbablePrime()) {
      mSeen.add(n);
    }
    return n;
  }
}
