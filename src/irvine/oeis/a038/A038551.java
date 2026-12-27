package irvine.oeis.a038;

import irvine.oeis.FiniteSequence;
import irvine.oeis.a003.A003173;

/**
 * A038551 First differences of A003173.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A038551 extends FiniteSequence {

  /** Construct the sequence. */
  public A038551() {
    super(0, FINITE, new int[0]);
    final A003173 heegner = new A003173();
    for (int k = 2; k <= heegner.size(); ++k) {
      add(heegner.a(k).subtract(heegner.a(k - 1)));
    }
  }
}
