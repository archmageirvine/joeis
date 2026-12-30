package irvine.oeis.a351;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a019.A019565;
import irvine.oeis.a304.A304759;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A351031 a(n) = Product_{d|n, d&lt;n} A019565(A304759(d)).
 * @author Gregory Morse
 */
public class A351031 extends Sequence1 {

  private final DirectSequence mSeq;
  private long mN = 0;

  /**
   * Construct products over proper divisors.
   * @param seq binary encoding of the selected ternary digits
   */
  protected A351031(final Sequence seq) {
    final A019565 squarefree = new A019565();
    mSeq = DirectSequence.create(new SimpleTransformSequence(1, seq, squarefree::a));
  }

  /** Construct the sequence. */
  public A351031() {
    this(new A304759());
  }

  @Override
  public Z next() {
    Z prod = Z.ONE;
    for (final Z d : Jaguar.factor(++mN).divisors()) {
      if (d.longValue() != mN) {
        prod = prod.multiply(mSeq.a(d));
      }
    }
    return prod;
  }
}
