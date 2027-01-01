package irvine.oeis.a308;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a007.A007304;

/**
 * A308339 Sphenic number indices of A215217.
 * @author Gregory Morse
 */
public class A308339 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A308339() {
    super(1, 1, new A007304(), k -> Predicates.SQUARE_FREE.is(k.add(1)) && Functions.BIG_OMEGA.i(k.add(1)) == 3);
  }
}
