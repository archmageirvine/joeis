package irvine.oeis.a051;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a037.A037124;

/**
 * A051596 Numerical values or Gematriot of Hebrew letters {aleph, bet, ..., tav}.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A051596 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param letters size of alphabet
   */
  protected A051596(final int letters) {
    super(1, FINITE, new Z[0]);
    final A037124 values = new A037124();
    for (int k = 0; k < letters; ++k) {
      add(values.next());
    }
  }

  /** Construct the sequence. */
  public A051596() {
    this(22);
  }
}
