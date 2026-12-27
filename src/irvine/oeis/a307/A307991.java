package irvine.oeis.a307;

import irvine.oeis.FiniteSequence;
import irvine.oeis.IntersectionSequence;
import irvine.oeis.a000.A000045;
import irvine.oeis.a028.A028387;

/**
 * A307991 Fibonacci numbers of the form k^2 - k - 1 with integer k.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A307991 extends FiniteSequence {

  /** Construct the sequence. */
  public A307991() {
    super(1, FINITE, new int[0]);
    // De Weger proved there are only four distinct common terms.
    final IntersectionSequence seq = new IntersectionSequence(new A000045(), new A028387());
    for (int k = 0; k < 4; ++k) {
      add(seq.next());
    }
  }
}
