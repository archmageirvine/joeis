package irvine.oeis.a378;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a013.A013929;

/**
 * A378373 Number of composite numbers (A002808) between consecutive nonsquarefree numbers (A013929), exclusive.
 * @author Gregory Morse
 */
public class A378373 extends Sequence1 {

  private final A013929 mSeq = new A013929();
  private Z mLeft = mSeq.next();

  @Override
  public Z next() {
    final Z right = mSeq.next();
    long count = 0;
    for (Z k = mLeft.add(1); k.compareTo(right) < 0; k = k.add(1)) {
      if (!k.isProbablePrime()) {
        ++count;
      }
    }
    mLeft = right;
    return Z.valueOf(count);
  }
}
