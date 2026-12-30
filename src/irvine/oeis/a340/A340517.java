package irvine.oeis.a340;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.a066.A066085;

/**
 * A340517 Primitive orders of non-supersolvable groups.
 * @author Gregory Morse
 */
public class A340517 extends A066085 {

  @Override
  public Z next() {
    outer:
    while (true) {
      final Z n = super.next();
      // Non-supersolvable orders are closed under taking multiples.
      for (final Z p : Jaguar.factor(n).toZArray()) {
        if (isNonSupersolvableOrder(n.divide(p))) {
          continue outer;
        }
      }
      return n;
    }
  }
}
