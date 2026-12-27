package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import java.util.HashSet;
import java.util.Set;

/**
 * A380181 Distinct nonpositive values of A380180, negated, in order of appearance and with offset 0.
 * @author Gregory Morse
 */
public class A380181 extends Sequence0 {

  private final A380180 mRows = new A380180();
  private final Set<Z> mSeen = new HashSet<>();

  @Override
  public Z next() {
    while (true) {
      final Z value = mRows.next();
      if (value.signum() <= 0 && mSeen.add(value)) {
        return value.negate();
      }
    }
  }
}
