package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A087771 Primes p giving prime quadruples (30p+11, 30p+13, 30p+17, 30p+19).
 * @author Sean A. Irvine
 */
public class A087771 extends A000040 {

  @Override
  public Z next() {
    while (true) {
      final Z p = super.next();
      final Z t = p.multiply(30);
      if (t.add(11).isProbablePrime() && t.add(13).isProbablePrime() && t.add(17).isProbablePrime() && t.add(19).isProbablePrime()) {
        return p;
      }
    }
  }
}
