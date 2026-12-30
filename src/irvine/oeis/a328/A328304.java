package irvine.oeis.a328;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A328304 Numbers that are cubefree, but not squarefree and whose arithmetic derivative is not squarefree.
 * @author Gregory Morse
 */
public class A328304 extends FilterSequence {

  /** Construct the sequence. */
  public A328304() {
    super(1, new A000027(), n -> Jaguar.factor(n).maxExponent() == 2 && !Predicates.SQUARE_FREE.is(Functions.ARD.z(n)));
  }
}
