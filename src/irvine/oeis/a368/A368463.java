package irvine.oeis.a368;

import irvine.math.z.Z;
import irvine.oeis.a367.A367562;

/**
 * A368463 Parity of the iterates of the Christmas tree pattern map (A367508), read by rows.
 * @author Gregory Morse
 */
public class A368463 extends A367562 {

  @Override
  public Z next() {
    return super.next().and(Z.ONE);
  }
}
