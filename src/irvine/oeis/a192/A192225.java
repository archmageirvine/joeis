package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.IntersectionSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000045;
import irvine.oeis.a000.A000129;

/**
 * A192225 Numbers that are both Fibonacci and Pell.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A192225 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param count number of common terms
   * @param first nondecreasing sequence
   * @param second strictly increasing sequence
   */
  protected A192225(final int offset, final int count, final Sequence first, final Sequence second) {
    super(offset, FINITE, new Z[0]);
    final Sequence intersection = new IntersectionSequence(first, second);
    while (size() < count) {
      add(intersection.next());
    }
  }

  /** Construct the sequence. */
  public A192225() {
    this(1, 4, new A000045(), new A000129());
  }
}
