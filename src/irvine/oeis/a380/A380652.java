package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.transform.BinomialTransformTerms.Parity;

/**
 * A380652 Shifts left one place under the inverse modulo 2 binomial transform.
 * @author Gregory Morse
 */
public class A380652 extends MemorySequence {

  /** Construct the sequence. */
  public A380652() {
    super();
  }

  @Override
  protected Z computeNext() {
    final long n = size();
    return n == 0 ? Z.ONE : BinomialTransformTerms.parity(n - 1, Parity.INVERSE, this::a);
  }
}
