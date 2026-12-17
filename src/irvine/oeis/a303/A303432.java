package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A303432 Number of ways to write n as a*(2*a-1) + b*(2*b-1) + 2^c + 2^d, where a,b,c,d are nonnegative integers with a &lt;= b and c &lt;= d.
 * @author Gregory Morse
 */
public class A303432 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A303432() {
    super(1, k -> k.multiply(k.multiply(2).subtract(1)), k -> Z.TWO.pow(k));
  }
}
