package irvine.oeis.a275;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A275956 Numbers n for which A060502(n) = A275806(n); numbers whose factorial base representation has an equal number of distinct nonzero digits and occupied slopes.
 * @author Gregory Morse
 */
public class A275956 extends FilterSequence {

  /** Construct the sequence. */
  public A275956() {
    super(0, new A001477(), n -> {
      final int[] c = FactorialDigitArithmetic.slopes(n);
      return c[1] == c[2];
    });
  }
}
