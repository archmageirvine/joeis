package irvine.oeis.a109;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A109750 Admirable triangular numbers.
 * @author Gregory Morse
 */
public class A109750 extends FilterSequence {

  /** Construct the sequence. */
  public A109750() {
    super(1, new A000217().skip(1), n -> {
      final Z d = Functions.SIGMA1.z(n).subtract(n.multiply2());
      return d.signum() > 0 && d.isEven() && d.divide2().compareTo(n) < 0 && n.mod(d.divide2()).isZero();
    });
  }
}
