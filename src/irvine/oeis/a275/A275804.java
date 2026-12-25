package irvine.oeis.a275;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A275804 Numbers with at most one nonzero digit on each digit slope of the factorial base representation of n.
 * @author Gregory Morse
 */
public class A275804 extends FilterSequence {

  /** Construct the sequence. */
  public A275804() {
    super(0, new A001477(), n -> {
      final int[] c = FactorialDigitArithmetic.slopes(n);
      return c[0] == c[1];
    });
  }
}
