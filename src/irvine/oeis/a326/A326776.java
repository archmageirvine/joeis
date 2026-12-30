package irvine.oeis.a326;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a018.A018252;

/**
 * A326776 a(n) is the smallest divisor of the n-th nonprime number (A018252(n)) not already in the sequence.
 * @author Gregory Morse
 */
public class A326776 extends Sequence1 {

  private final A018252 mNonprimes = new A018252();
  private final HashSet<Z> mUsed = new HashSet<>();

  @Override
  public Z next() {
    for (final Z d : Jaguar.factor(mNonprimes.next()).divisorsSorted()) {
      if (mUsed.add(d)) {
        return d;
      }
    }
    throw new IllegalStateException();
  }
}
