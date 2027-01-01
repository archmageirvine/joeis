package irvine.oeis.a350;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A350575 Squarefree numbers k such that k + (k reversed) is also squarefree.
 * @author Gregory Morse
 */
public class A350575 extends FilterSequence {

  /** Construct the sequence. */
  public A350575() {
    super(1, new A005117(), n -> Predicates.SQUARE_FREE.is(n.add(Functions.REVERSE.z(n))));
  }
}
