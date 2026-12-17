package irvine.oeis.a303;

import irvine.math.z.Binomial;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A303639 Number of ways to write n as a^2 + b^2 + binomial(2*c+1,c) + binomial(2*d+1,d), where a,b,c,d are nonnegative integers with a &lt;= b and c &lt;= d.
 * @author Gregory Morse
 */
public class A303639 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A303639() {
    super(1, k -> k.square(), k -> Binomial.binomial(k.multiply2().add(1), k));
  }
}
