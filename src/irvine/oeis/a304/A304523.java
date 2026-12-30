package irvine.oeis.a304;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A304523 Number of ordered ways to write n as the sum of a Lucas number (A000032) and a positive odd squarefree number.
 * @author Gregory Morse
 */
public class A304523 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A304523() {
    super(1, k -> k > 0 && Predicates.LUCAS.is(k),
      m -> (m & 1) != 0 && Predicates.SQUARE_FREE.is(m));
  }
}
