package irvine.oeis.a235;

import java.util.Collections;
import java.util.Iterator;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A235168 Triangle read by rows: row n gives digits of n in primorial base.
 * @author Gregory Morse
 */
public class A235168 extends Sequence0 {

  private Iterator<Z> mDigits = Collections.emptyIterator();
  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    if (!mDigits.hasNext()) {
      mN = mN.add(1);
      mDigits = PrimorialDigits.digits(mN).iterator();
    }
    return mDigits.next();
  }
}
