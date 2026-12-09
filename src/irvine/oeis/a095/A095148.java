package irvine.oeis.a095;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.BinomialTransformTerms;

/**
 * A095148 Shifts left under antidiagonal sums of the table (A095788) of iterated binomial transforms of this sequence.
 * sequence.
 * @author Gregory Morse
 */
public class A095148 extends MemorySequence {

  /** Construct the sequence. */
  public A095148() {
    super();
  }

  @Override
  protected Z computeNext() {
    final int n = size();
    return n == 0 ? Z.ONE : Integers.SINGLETON.sum(0, n - 1, j -> BinomialTransformTerms.weighted(n - 1 - j, j, this::a));
  }
}
