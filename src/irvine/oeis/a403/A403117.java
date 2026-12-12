package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a033.A033833;

/**
 * A403117 a(n) is the smallest highly factorable number (A033833) which is divisible by prime(n).
 * @author Sean A. Irvine
 */
public class A403117 extends A000040 {

  private final DirectSequence mA = DirectSequence.create(new A033833());

  @Override
  public Z next() {
    final Z p = super.next();
    long k = 0;
    while (true) {
      final Z h = mA.a(++k);
      if (h.mod(p).isZero()) {
        return h;
      }
    }
  }
}
