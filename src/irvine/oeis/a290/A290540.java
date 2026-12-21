package irvine.oeis.a290;

import irvine.oeis.CirculantDeterminant;
import irvine.oeis.LambdaSequence;

/**
 * A290540 Determinant of circulant matrix of order 10 with entries in the first row that are (-1)^(j-1)*Sum_{k&gt;=0} (-1)^k*binomial(n, 10*k+j-1), for j=1..10.
 * @author Gregory Morse
 */
public class A290540 extends LambdaSequence {

  /** Construct the sequence. */
  public A290540() {
    super(0, n -> CirculantDeterminant.twistedBinomial(Math.toIntExact(n), 10));
  }
}
