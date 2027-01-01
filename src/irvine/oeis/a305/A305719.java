package irvine.oeis.a305;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A305719 Numbers whose squares have the same first and last digits.
 * @author Gregory Morse
 */
public class A305719 extends FilterSequence {

  /** Construct the sequence. */
  public A305719() {
    super(1, new A000027(), k -> {
      final Z s = k.square();
      return Functions.LEADING_DIGIT.i(s) == s.mod(10);
    });
  }
}
