package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.a376.A376996;

/**
 * A377009 Number of odd terms in the Collatz trajectory of k = 4n-1 which are a new record high among its odd terms.
 * @author Gregory Morse
 */
public class A377009 extends A376996 {

  @Override
  public Z next() {
    super.next();
    super.next();
    final Z result = super.next();
    super.next();
    return result;
  }
}
