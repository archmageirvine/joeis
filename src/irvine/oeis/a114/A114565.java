package irvine.oeis.a114;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A114565 Dropping first and last digit of n leaves its largest prime factor.
 * @author Gregory Morse
 */
public class A114565 extends FilterSequence {

  /** Construct the sequence. */
  public A114565() {
    super(1, new A000027(), k -> k.compareTo(Z.valueOf(100)) >= 0 && k.divide(10).mod(Z.TEN.pow(Functions.DIGIT_LENGTH.i(k) - 2)).equals(Functions.GPF.z(k)));
  }
}
