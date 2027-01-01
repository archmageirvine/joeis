package irvine.oeis.a174;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;

/**
 * A174051 Composite numbers of the form x^2+y^2, gcd(x,y) = 1.
 * @author Gregory Morse
 */
public class A174051 extends FilterSequence {

  /** Construct the sequence. */
  public A174051() {
    super(1, new A002808(), n -> {
      if (n.mod(4) == 0) {
        return false;
      }
      for (final Z p : Jaguar.factor(n).toZArray()) {
        if (p.mod(4) == 3) {
          return false;
        }
      }
      return true;
    });
  }
}
