package irvine.oeis.a290;

import irvine.oeis.CirculantDeterminant;
import irvine.oeis.LambdaSequence;

/**
 * A290539 Determinant of circulant matrix of order eight with entries in the first row that are (-1)^(j-1) * Sum_{k&gt;=0} (-1)^k*binomial(n,8*k+j-1), for j=1..8.
 * @author Gregory Morse
 */
public class A290539 extends LambdaSequence {

  /** Construct the sequence. */
  public A290539() {
    super(0, n -> CirculantDeterminant.twistedBinomial(Math.toIntExact(n), 8));
  }
}
