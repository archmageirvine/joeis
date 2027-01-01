package irvine.oeis.a380;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a308.A308778;

/**
 * A380787 Odd positive integers k whose continued fraction for sqrt(k) has a central term equal to either floor(sqrt(k)) or floor(sqrt(k)) - 1.
 * @author Gregory Morse
 */
public class A380787 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A380787() {
    super(1, 0, new A308778(), (n, v) -> {
      if ((n & 1) == 0 || v.signum() <= 0) {
        return false;
      }
      final long r = Functions.SQRT.l(n);
      return v.longValue() == r || v.longValue() == r - 1;
    });
  }
}
