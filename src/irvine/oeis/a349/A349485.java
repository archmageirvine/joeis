package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001101;

/**
 * A349485 Moran numbers whose arithmetic derivative is also a Moran number (A001101).
 * @author Gregory Morse
 */
public class A349485 extends FilterSequence {

  /** Construct the sequence. */
  public A349485() {
    super(1, new A001101(), n -> {
      final Z d = Functions.ARD.z(n);
      final long s = Functions.DIGIT_SUM.l(d);
      return s != 0 && d.mod(s) == 0 && d.divide(s).isProbablePrime();
    });
  }
}
