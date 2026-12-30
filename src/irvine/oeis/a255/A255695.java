package irvine.oeis.a255;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A255695 Decimal expansion of the Plouffe sum S(1,1) = Sum_{n &gt;= 1} 1/(n*(exp(Pi*n)-1)).
 * @author Gregory Morse
 */
public class A255695 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A255695() {
    this(-1, 1, 1);
  }

  /**
   * Plouffe sum S(k,m).
   * @param offset first index
   * @param k exponent of the summation index
   * @param m multiplier of pi
   */
  protected A255695(final int offset, final int k, final int m) {
    super(offset, 1, n -> CR.PI.multiply(m).multiply(n).exp().subtract(1).multiply(Z.valueOf(n).pow(k)).inverse());
  }
}
