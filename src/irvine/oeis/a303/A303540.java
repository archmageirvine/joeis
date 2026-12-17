package irvine.oeis.a303;

import irvine.math.z.Binomial;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A303540 Number of ways to write n as a^2 + b^2 + binomial(2*c,c) + binomial(2*d,d), where a,b,c,d are nonnegative integers with a &lt;= b and c &lt;= d.
 * @author Gregory Morse
 */
public class A303540 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A303540() {
    super(1, k -> k.square(), k -> Binomial.binomial(k.multiply2(), k));
  }
}
