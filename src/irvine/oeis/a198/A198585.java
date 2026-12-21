package irvine.oeis.a198;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A198585 The second odd number appearing in the Collatz sequence starting with A198584(n).
 * @author Gregory Morse
 */
public class A198585 extends A198584 {

  @Override
  public Z next() {
    return Functions.COLLATZ.z(super.next()).makeOdd();
  }
}
