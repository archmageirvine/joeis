package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a268.A268671;

/**
 * A277821 Inverse permutation to A277820.
 * @author Gregory Morse
 */
public class A277821 extends Sequence1 {

  private final A268671 mRows = new A268671();
  private final A277818 mCols = new A277818();

  @Override
  public Z next() {
    final Z r = mRows.next();
    final Z d = r.add(mCols.next()).subtract(2);
    return d.multiply(d.add(1)).divide2().add(r);
  }
}
