package irvine.oeis.a331;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;
import irvine.oeis.transform.GeometricPolynomialSum;

/**
 * A331637 Number of binary matrices with nonzero rows, a total of n ones and each column with the same number of ones.
 * @author Gregory Morse
 */
public class A331637 extends LambdaSequence {

  /** Construct the sequence. */
  public A331637() {
    super(1, n -> DivisorAggregate.sum(Z.valueOf(n), d -> GeometricPolynomialSum.sum(n,
      j -> Binomial.binomial(j, n / d.longValueExact()).pow(d.intValueExact()))));
  }
}
