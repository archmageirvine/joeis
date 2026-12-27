package irvine.oeis.a350;

import irvine.oeis.InterleaveSequence;
import irvine.oeis.a000.A000004;
import irvine.oeis.gf.SeriesReversionSequence;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A350482 G.f. A(x) = Sum_{n&gt;=1} a(n)*x^(2*n-1) satisfies: A(x^3*R(x)) = x^4 - x^6, where A(R(x)) = x.
 * @author Gregory Morse
 */
public class A350482 extends AffineSubsequence {

  /** Construct the sequence. */
  public A350482() {
    super(1, new SeriesReversionSequence(1, new InterleaveSequence(1, new A350483(), new A000004())), 2, -1);
  }
}
