package irvine.oeis.a336;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a326.A326144;

/**
 * A336555 Numbers k for which A326144(k) &lt;&gt; A336566(k).
 * @author Gregory Morse
 */
public class A336555 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A336555() {
    super(1, 1, new Combiner(new A326144(), new A336566(), Combiner.SUBTRACT), v -> !v.isZero());
  }
}
