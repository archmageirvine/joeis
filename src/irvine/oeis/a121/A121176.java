package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * A121176 Union of {8, 9, 18}, S, 2S and 4S, where S = squarefree numbers (A005117).
 * @author Gregory Morse
 */
public class A121176 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A121176() {
    super(1, 1, k -> k == 9 || k == 18 || ((k & 15) != 0 && Predicates.SQUARE_FREE.is(Functions.MAKE_ODD.z(k))));
  }
}
