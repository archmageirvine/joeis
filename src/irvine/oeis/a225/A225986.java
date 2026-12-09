package irvine.oeis.a225;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OrthogonalBinaryVectors;

/**
 * A225986 Number of pairs of orthogonal (-x,y) vectors of length 1*(x+y), where x/y is the n-th rational &lt;= 1, ordered first by y and then x, e.g. 1/1, 1/2, 1/3, 2/3, 1/4, 3/4 ...
 * ordered first by y and then x, e.g. 1/1, 1/2, 1/3, 2/3, 1/4, 3/4 ...
 * @author Gregory Morse
 */
public class A225986 extends LambdaSequence {

  /** Construct the sequence. */
  public A225986() {
    this(new OrthogonalBinaryVectors.ByRatio());
  }

  private A225986(final OrthogonalBinaryVectors.ByRatio ratios) {
    super(1, n -> ratios.count(Math.toIntExact(n), 1));
  }
}
