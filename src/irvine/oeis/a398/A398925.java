package irvine.oeis.a398;

import irvine.factor.factor.Jaguar;
import irvine.math.group.ReducedTotientRange;
import irvine.oeis.FilterSequence;
import irvine.oeis.a396.A396684;

/**
 * A398925 Nonsquarefree m, with 2*m being in the range of reduced totient function (A002322), such that there exists no k such that A046073(k) = m.
 * @author Gregory Morse
 */
public class A398925 extends FilterSequence {

  /** Construct the sequence. */
  public A398925() {
    super(new A396684(), n -> !Jaguar.factor(n).isSquareFree() && !ReducedTotientRange.containsSquareCount(n));
  }
}
