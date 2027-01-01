package irvine.oeis.a295;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a002.A002487;

/**
 * A295149 Numbers n such that gcd(A002487(n), A002487(n+2)) &gt; 1.
 * @author Gregory Morse
 */
public class A295149 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A295149() {
    super(1, 0, new Combiner(new A002487(), new A002487().skip(2), Combiner.GCD), v -> !v.isOne());
  }
}
