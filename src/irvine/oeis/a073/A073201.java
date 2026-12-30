package irvine.oeis.a073;

import java.util.function.UnaryOperator;

import irvine.lisp.SExpression;
import irvine.math.z.Z;
import irvine.oeis.CatalanBlockCycleSequence;
import irvine.oeis.Sequence;
import irvine.util.Permutation;

/**
 * A073201 Array of cycle count sequences for the table A073200.
 * @author Gregory Morse
 */
public class A073201 extends A073200 {

  protected Z statistic(final int[] p) {
    return Z.valueOf(Permutation.countCycles(p));
  }

  @Override
  protected Sequence row(final UnaryOperator<SExpression> f) {
    return new CatalanBlockCycleSequence(f, this::statistic) { };
  }
}
