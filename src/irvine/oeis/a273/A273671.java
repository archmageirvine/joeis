package irvine.oeis.a273;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a007.A007305;
import irvine.oeis.a047.A047679;
import irvine.oeis.a270.A270436;
import irvine.oeis.a270.A270437;

/**
 * A273671 Permutation of natural numbers: a(n) = A270436(A007305(n+1)) * A270437(A047679(n-1)).
 * @author Gregory Morse
 */
public class A273671 extends Sequence1 {

  private final Sequence mNum = new A007305().skip(2);
  private final A047679 mDen = new A047679();
  private final DirectSequence mPositive = DirectSequence.create(new A270436());
  private final A270437 mNegative = new A270437();

  @Override
  public Z next() {
    return mPositive.a(mNum.next()).multiply(mNegative.a(mDen.next()));
  }
}
