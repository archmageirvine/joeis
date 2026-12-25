package irvine.oeis.a275;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A275805 Indices of nonsquarefree terms in A275734; numbers with at least one digit slope (in their factorial base representation) with multiple nonzero digits. (See comments for the exact definition).
 * @author Gregory Morse
 */
public class A275805 extends FilterSequence {

  /** Construct the sequence. */
  public A275805() {
    super(1, new A000027(), n -> {
      final int[] c = FactorialDigitArithmetic.slopes(n);
      return c[0] > c[1];
    });
  }
}
