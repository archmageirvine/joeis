package irvine.oeis.a098;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A098549 A098548(A098548(n)).
 * @author Gregory Morse
 */
public class A098549 extends Sequence1 {

  private final DirectSequence mSource = DirectSequence.create(new A098548());
  private long mN = 0;

  @Override
  public Z next() {
    return mSource.a(mSource.a(++mN));
  }
}
