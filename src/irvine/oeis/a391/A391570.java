package irvine.oeis.a391;

import irvine.math.z.Z;
import irvine.oeis.CarrylessQuotients;
import irvine.oeis.LambdaSequence;

/**
 * A391570 a(n) is the smallest odd k &gt; 1 such that k*n = A048720(k,m) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391570 extends LambdaSequence {

  /** Construct the sequence. */
  public A391570() {
    this(2, true, false);
  }

  /**
   * Choose the rank in the odd stream and whether to return the quotient.
   * @param rank one-based rank, counting the trivial multiplier 1
   * @param polynomialDivision whether division, rather than multiplication, is carryless
   * @param quotient whether to return the quotient instead of the multiplier
   */
  protected A391570(final int rank, final boolean polynomialDivision, final boolean quotient) {
    super(1, n -> CarrylessQuotients.term(Z.valueOf(n), rank, 2, polynomialDivision, quotient));
  }
}
