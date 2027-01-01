package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A308981 Nonnegative integers k such that k^3 - 2*k^2 + k - 1 is not composite.
 * @author Gregory Morse
 */
public class A308981 extends FilterSequence {

  /** Construct the sequence. */
  public A308981() {
    super(1, new A001477(), k -> {
      final Z m = k.multiply(k.subtract(1).square()).subtract(1);
      return m.compareTo(Z.ONE) <= 0 || m.isProbablePrime();
    });
  }
}
