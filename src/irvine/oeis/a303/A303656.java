package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A303656 Number of ways to write n as a^2 + b^2 + 3^c + 5^d, where a,b,c,d are nonnegative integers with a &lt;= b.
 * @author Gregory Morse
 */
public class A303656 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A303656() {
    super(1, 2, k -> k.square(), k -> Z.THREE.pow(k), k -> Z.FIVE.pow(k));
  }
}
