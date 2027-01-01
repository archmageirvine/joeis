package irvine.oeis.a159;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;

/**
 * A159251 Composite numbers whose digit sum is a single-digit prime.
 * @author Gregory Morse
 */
public class A159251 extends FilterSequence {

  /** Construct the sequence. */
  public A159251() {
    super(1, new A002808(), n -> {
      final Z s = Functions.DIGIT_SUM.z(n);
      return s.compareTo(10) < 0 && s.isProbablePrime();
    });
  }
}
