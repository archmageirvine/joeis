package irvine.oeis.a350;

import irvine.oeis.InterleaveSequence;
import irvine.oeis.a000.A000004;
import irvine.oeis.gf.SeriesReversionSequence;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A350480 G.f. A(x) = Sum_{n&gt;=1} a(n)*x^(3*n-2) satisfies: A(x^2*R(x)) = x^3 - x^6, where A(R(x)) = x.
 * @author Gregory Morse
 */
public class A350480 extends AffineSubsequence {

  /** Construct the sequence. */
  public A350480() {
    super(1, new SeriesReversionSequence(1, new InterleaveSequence(1, new A350481(), new A000004(), new A000004())), 3, -2);
  }
}
