package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A303637 Number of ways to write n as x^2 + y^2 + 2^z + 5*2^w, where x,y,z,w are nonnegative integers with x &lt;= y.
 * @author Gregory Morse
 */
public class A303637 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A303637() {
    super(1, 2, k -> k.square(), k -> Z.TWO.pow(k), k -> Z.TWO.pow(k).multiply(5));
  }
}
