package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A303543 Number of ways to write n as a^2 + b^2 + C(k) + C(m) with 0 &lt;= a &lt;= b and 0 &lt; k &lt;= m, where C(k) denotes the Catalan number binomial(2k,k)/(k+1).
 * @author Gregory Morse
 */
public class A303543 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A303543() {
    super(1, k -> k.square(), k -> Functions.CATALAN.z(k.add(1)));
  }
}
