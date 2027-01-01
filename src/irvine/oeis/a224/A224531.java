package irvine.oeis.a224;

import java.util.Collections;
import java.util.Iterator;

import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a007.A007374;

/**
 * A224531 Triangle in which row n &gt; 1 has the n values x such that phi(x) = A007374(n), We define the first row to be 0.
 * @author Gregory Morse
 */
public class A224531 extends Sequence1 {

  private final A007374 mSeq = new A007374();
  private Iterator<Z> mRow = Collections.singleton(Z.ZERO).iterator();

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      mRow = InverseEuler.inversePhi(mSeq.next()).iterator();
    }
    return mRow.next();
  }
}
