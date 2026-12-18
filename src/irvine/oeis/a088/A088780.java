package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.a082.A082776;

/**
 * A088780 a(1) = 9, a(n) = smallest palindromic multiple of a(n-1) obtained by inserting digits anywhere in a(n-1).
 * @author Gregory Morse
 */
public class A088780 extends A082776 {

  @Override
  protected Z first() {
    return Z.NINE;
  }
}
