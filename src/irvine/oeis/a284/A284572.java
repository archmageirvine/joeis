package irvine.oeis.a284;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a005.A005117;
import irvine.oeis.a065.A065642;
import irvine.oeis.memory.SequenceOrdinals;

/**
 * A284572 Permutation of natural numbers: a(1) = 1, a(2n) = A005117(1+a(n)), a(2n+1) = A065642(1+a(n)).
 * @author Gregory Morse
 */
public class A284572 extends CachedSequence {

  private final SequenceOrdinals mSquarefree = new SequenceOrdinals(new A005117());
  private final A065642 mSuccessor = new A065642();

  /**
   * Construct the inverse permutation.
   * @param offset index shift in the prime-support branch
   */
  protected A284572(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A284572() {
    this(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n < 2) {
      return index.subtract(getOffset()).add(1);
    }
    final Z k = a(n / 2);
    return (n & 1) == 0 ? mSquarefree.at(k.add(1)) : mSuccessor.a(k.add(getOffset()));
  }
}
