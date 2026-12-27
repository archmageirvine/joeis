package irvine.oeis.a082;

import irvine.lisp.SExpression;
import irvine.math.z.Z;
import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.Sequence0;
import irvine.oeis.a059.A059905;

/**
 * A082857 Inverse function of N -&gt; N injection A082856.
 * @author Gregory Morse
 */
public class A082857 extends Sequence0 {

  private final A059905 mEvenBits = new A059905();
  private Z mN = Z.NEG_ONE;

  private SExpression decode(final Z n) {
    if (n.isZero()) {
      return new SExpression();
    }
    if (n.isEven()) {
      return null;
    }
    final SExpression left = decode(mEvenBits.a(n.shiftRight(2)));
    final SExpression right = decode(mEvenBits.a(n.divide2()));
    return left == null || right == null ? null : SExpression.cons(left, right);
  }

  Z rank(final Z n) {
    final SExpression tree = decode(n);
    return tree == null ? Z.ZERO : CatalanTreeRanks.rank(tree.toZ());
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return rank(mN);
  }
}
