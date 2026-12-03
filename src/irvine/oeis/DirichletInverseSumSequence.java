package irvine.oeis;

import irvine.math.z.Z;

/**
 * An arithmetic function plus its Dirichlet inverse.
 * @author Gregory Morse
 */
public class DirichletInverseSumSequence extends DirichletInverseSequence {

  /**
   * Construct the sum of an arithmetic function with its inverse.
   * @param sequence underlying function, starting at index one with value one
   */
  protected DirichletInverseSumSequence(final Sequence sequence) {
    super(new PrependSequence(0, sequence, new long[0]));
  }

  @Override
  public Z next() {
    final Z inverse = super.next();
    return inverse.add(mSeq.a(mN - 1));
  }
}
