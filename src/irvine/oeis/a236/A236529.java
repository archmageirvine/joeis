package irvine.oeis.a236;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a069.A069607;

/**
 * A236529 Primes arising in A069607.
 * @author Gregory Morse
 */
public class A236529 extends Sequence1 {

  private final A069607 mSeq = new A069607();
  private final StringBuilder mDigits = new StringBuilder();

  @Override
  public Z next() {
    return new Z(mDigits.append(mSeq.next()).toString());
  }
}
