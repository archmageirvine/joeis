package irvine.oeis.a054;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Ranks Stern-Brocot fractions in canonical order by sum or denominator.
 * @author Gregory Morse
 */
class SternBrocotCanonicalRank extends Sequence1 {

  private final boolean mRight;
  private Z mN = Z.ZERO;

  SternBrocotCanonicalRank(final boolean right) {
    mRight = right;
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    final Z k = mN.subtract(1);
    // Enumerate the root, then the subtree with binary prefix 11.
    final Z node = mRight && !k.isZero() ? k.setBit(k.bitLength()) : mN;
    Z lp = Z.ZERO;
    Z lq = Z.ONE;
    Z rp = Z.ONE;
    Z rq = Z.ZERO;
    for (int j = node.bitLength() - 2; j >= 0; --j) {
      if (node.testBit(j)) {
        lp = lp.add(rp);
        lq = lq.add(rq);
      } else {
        rp = rp.add(lp);
        rq = rq.add(lq);
      }
    }
    final Z p = lp.add(rp);
    final Z q = lq.add(rq);
    final Z limit = mRight ? p : p.add(q);
    final Z num = mRight ? q : p;
    Z rank = Z.ZERO;
    for (Z d = mRight ? Z.ONE : Z.TWO; d.compareTo(limit) < 0; d = d.add(1)) {
      rank = rank.add(Functions.PHI.z(d));
    }
    for (Z a = Z.ONE; a.compareTo(num) <= 0; a = a.add(1)) {
      if (a.gcd(limit).isOne()) {
        rank = rank.add(1);
      }
    }
    return rank;
  }
}
