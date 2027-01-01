package irvine.oeis.a361;

import java.util.Collections;
import java.util.Iterator;

import irvine.math.z.InverseUnitary;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A361966 Irregular table read by rows in which the n-th row consists of all the numbers m such that uphi(m) = n, where uphi is the unitary totient function (A047994).
 * @author Gregory Morse
 */
public class A361966 extends Sequence1 {

  private Iterator<Z> mIt = Collections.emptyIterator();
  private long mN = 0;

  @Override
  public Z next() {
    while (!mIt.hasNext()) {
      mIt = InverseUnitary.phi(Z.valueOf(++mN)).iterator();
    }
    return mIt.next();
  }
}
