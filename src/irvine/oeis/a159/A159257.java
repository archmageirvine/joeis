package irvine.oeis.a159;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A159257 Rank deficiency of the Lights Out problem of size n.
 * @author Sean A. Irvine
 */
public class A159257 extends Sequence1 {

  private Z mA = Z.ZERO;
  private Z mB = Z.ONE;
  private Z mC = Z.ZERO;
  private Z mD = Z.ONE;

  protected int deficiency(final boolean toric) {
    // Advance F(n+1) = x*F(n) + F(n-1) at both x and x+1 over GF(2).
    final Z f = mB.shiftLeft(1).xor(mA);
    final Z g = mD.shiftLeft(1).xor(mD).xor(mC);
    mA = mB;
    mB = f;
    mC = mD;
    mD = g;
    // Euclidean elimination on the two bit vectors. In the toric case
    // the polynomials have extra factors x and x+1, respectively.
    Z a = toric ? f.shiftLeft(1) : f;
    Z b = toric ? g.shiftLeft(1).xor(g) : g;
    while (true) {
      if (a.bitLength() < b.bitLength()) {
        final Z t = a;
        a = b;
        b = t;
      }
      a = a.xor(b.shiftLeft(a.bitLength() - b.bitLength()));
      if (a.isZero()) {
        return b.bitLength() - 1;
      }
    }
  }

  @Override
  public Z next() {
    return Z.valueOf(deficiency(false));
  }
}
