package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A303401 Number of ways to write n as a*(3*a-1)/2 + b*(3*b-1)/2 + 3^c + 3^d with a,b,c,d nonnegative integers.
 * @author Gregory Morse
 */
public class A303401 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A303401() {
    super(1, k -> k.multiply(k.multiply(3).subtract(1)).divide(2), k -> Z.THREE.pow(k));
  }
}
