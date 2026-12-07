package irvine.oeis.a091;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.memory.SequenceOrdinals;

/**
 * A091246 Inverse function of A091242: position in A091242 if the n-th GF(2)[X] polynomial is reducible, 0 otherwise.
 * otherwise.
 * @author Gregory Morse
 */
public class A091246 extends CachedSequence {

  /** Construct the sequence. */
  public A091246() {
    super(1);
  }

  private final SequenceOrdinals mReducible = new SequenceOrdinals(new A091242());

  @Override
  protected Z compute(final Z n) {
    return n.compareTo(Z.THREE) > 0 && !BinaryPolynomial.isIrreducible(n) ? mReducible.count(n) : Z.ZERO;
  }
}
