package irvine.oeis.a161;

import irvine.factor.util.FactorUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a025.A025487;

/**
 * A161812 Numbers with decreasing but not strictly decreasing prime signature.
 * @author Gregory Morse
 */
public class A161812 extends FilterSequence {

  /** Construct the sequence. */
  public A161812() {
    super(1, new A025487(), n -> {
      final int[] e = FactorUtils.primeSignature(n);
      for (int i = 1; i < e.length; ++i) {
        if (e[i] == e[i - 1]) {
          return true;
        }
      }
      return false;
    });
  }
}
