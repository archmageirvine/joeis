package irvine.oeis.a158;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A158195 Prime numbers such that sum of digits is even semiprime.
 * @author Gregory Morse
 */
public class A158195 extends FilterSequence {

  /** Construct the sequence. */
  public A158195() {
    super(1, new A000040(), n ->
      Functions.DIGIT_SUM.z(10, n).isEven() && Functions.BIG_OMEGA.z(Functions.DIGIT_SUM.z(10,
        n)).equals(Z.valueOf(2)));
  }
}
