package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.SymmetricSumRepresentations;

/**
 * A302981 Number of ways to write n as x^2 + 2*y^2 + 2^z + 2^w, where x,y,z,w are nonnegative integers with z &lt;= w.
 * @author Gregory Morse
 */
public class A302981 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A302981() {
    super(1, 2, k -> Z.TWO.pow(k), k -> k.square(), k -> k.square().multiply(2));
  }
}
