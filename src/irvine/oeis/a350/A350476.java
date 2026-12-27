package irvine.oeis.a350;

import irvine.oeis.InterleaveSequence;
import irvine.oeis.a000.A000004;
import irvine.oeis.gf.SeriesReversionSequence;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A350476 G.f. A(x) = Sum_{n&gt;=1} a(n)*x^(3*n-2) satisfies: A(x*R(x)) = x^2 - x^5, where A(R(x)) = x.
 * @author Gregory Morse
 */
public class A350476 extends AffineSubsequence {

  /** Construct the sequence. */
  public A350476() {
    super(1, new SeriesReversionSequence(1, new InterleaveSequence(1, new A350477(), new A000004(), new A000004())), 3, -2);
  }
}
