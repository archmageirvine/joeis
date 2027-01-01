package irvine.oeis.a159;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a144.A144338;

/**
 * A159902 Concatenation of the first n terms of A144338.
 * @author Gregory Morse
 */
public class A159902 extends Sequence1 {

  private final A144338 mSeq = new A144338();
  private final StringBuilder mDigits = new StringBuilder();

  @Override
  public Z next() {
    return new Z(mDigits.append(mSeq.next()).toString());
  }
}
