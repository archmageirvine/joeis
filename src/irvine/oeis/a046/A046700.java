package irvine.oeis.a046;

import irvine.oeis.FiniteSequence;

/**
 * A046700 a(1) = a(2) = a(3) = 1, a(n) = a(n - a(n-1)) + a(n - a(n-3)) for 3 &lt; n &lt; 165.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A046700 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param lag first lag
   */
  protected A046700(final int lag) {
    super(1, FINITE, 1, 1, 1);
    for (int n = 4; ; ++n) {
      final int j = n - a(n - lag).intValueExact();
      final int k = n - a(n - 3).intValueExact();
      if (j < 1 || k < 1) {
        break;
      }
      add(a(j).add(a(k)));
    }
  }

  /** Construct the sequence. */
  public A046700() {
    this(1);
  }
}
