package irvine.oeis.a290;

import irvine.oeis.CirculantDeterminant;
import irvine.oeis.LambdaSequence;

/**
 * A290535 Determinant of circulant matrix of order 6 with entries in the first row (-1)^(j-1)*Sum_{k&gt;=0} (-1)^k*binomial(n, 6*k + j - 1), j=1..6.
 * @author Gregory Morse
 */
public class A290535 extends LambdaSequence {

  /** Construct the sequence. */
  public A290535() {
    super(0, n -> CirculantDeterminant.twistedBinomial(Math.toIntExact(n), 6));
  }
}
