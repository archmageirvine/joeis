package irvine.oeis.a361;

import java.util.Collections;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A361922 Infinitary phi-practical numbers: numbers m such that each k &lt;= m is a subsum of a the multiset {iphi(d) : d infinitary divisor of m}, where iphi is an infinitary analog of Euler's phi function (A091732).
 * {iphi(d) : d infinitary divisor of m}, where iphi is an infinitary analog of Euler's phi function (A091732).
 * @author Gregory Morse
 */
public class A361922 extends AbstractSequence {

  /** Construct the sequence. */
  public A361922() {
    super(1);
  }

  private Z mN = Z.ZERO;
  @Override
  public Z next() {
    while (true) {
      mN = mN.add(1);
      final List<Z> weights = A361923.totients(mN);
      Collections.sort(weights);
      Z bound = Z.ZERO;
      for (final Z w : weights) {
        if (w.compareTo(bound.add(1)) > 0) {
          break;
        }
        bound = bound.add(w);
      }
      if (bound.compareTo(mN) >= 0) {
        return mN;
      }
    }
  }
}
