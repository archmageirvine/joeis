package irvine.oeis.a073;

import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;

import irvine.lisp.SExpression;
import irvine.math.z.Z;
import irvine.oeis.CatalanTreePermutation;
import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * A073200 Number of simple Catalan bijections of type B.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A073200 extends Sequence0 {

  private final List<Sequence> mRows = new ArrayList<>();
  private int mN = -1;
  private int mM = 0;

  protected Sequence row(final UnaryOperator<SExpression> f) {
    return new Sequence0() {
      private long mIndex = -1;

      @Override
      public Z next() {
        final Z tree = CatalanTreeRanks.unrank(Z.valueOf(++mIndex));
        return CatalanTreeRanks.rank(f.apply(SExpression.binexp2pars(tree)).toZ());
      }
    };
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
      mRows.add(row(CatalanTreePermutation.typeB(mN)));
    }
    return mRows.get(mM).next();
  }
}
