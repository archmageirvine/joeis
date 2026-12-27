package irvine.oeis.a350;

import irvine.oeis.InterleaveSequence;
import irvine.oeis.a000.A000004;
import irvine.oeis.gf.SeriesReversionSequence;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A350474 G.f. A(x) = Sum_{n&gt;=1} a(n)*x^(2*n-1) satisfies: A(x*R(x)) = x^2 - x^4, where A(R(x)) = x.
 * @author Gregory Morse
 */
public class A350474 extends AffineSubsequence {

  /** Construct the sequence. */
  public A350474() {
    super(1, new SeriesReversionSequence(1, new InterleaveSequence(1, new A350475(), new A000004())), 2, -1);
  }
}
