package irvine.oeis.a030;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A030063 Fermat's Diophantine m-tuple: 1 + the product of any two distinct terms is a square.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A030063 extends FiniteSequence {

  private static boolean extendsTuple(final int[] tuple, final int length, final int n) {
    for (int j = 1; j < length; ++j) {
      if (!Predicates.SQUARE.is(1 + tuple[j] * n)) {
        return false;
      }
    }
    return true;
  }

  /**
   * Construct the sequence.
   * @param offset first index
   * @param start first positive element
   */
  protected A030063(final int offset, final int start) {
    super(offset, FINITE, Z.ZERO);
    final int[] tuple = new int[5];
    int length = 1;
    for (int n = start; length < tuple.length; ++n) {
      if (extendsTuple(tuple, length, n)) {
        tuple[length++] = n;
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A030063() {
    this(0, 1);
  }
}
