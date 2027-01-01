package irvine.oeis.a109;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A109600 Numbers n such that number of 1's in binary representation of n equals the number of digits required to write the prime factors of n.
 * @author Gregory Morse
 */
public class A109600 extends FilterSequence {

  /** Construct the sequence. */
  public A109600() {
    super(1, new A000027(), n -> {
      final FactorSequence fs = Jaguar.factor(n);
      int digits = 0;
      for (final Z p : fs.toZArray()) {
        digits += Functions.DIGIT_LENGTH.i(p) * fs.getExponent(p);
      }
      return n.bitCount() == digits;
    });
  }
}
