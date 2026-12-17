package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A303233 Number of ways to write n as a*(a+1)/2 + b*(b+1)/2 + 2^c + 2^d, where a,b,c,d are nonnegative integers with a &lt;= b and c &lt;= d.
 * @author Gregory Morse
 */
public class A303233 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A303233() {
    super(1, k -> k.multiply(k.add(1)).divide(2), k -> Z.TWO.pow(k));
  }
}
