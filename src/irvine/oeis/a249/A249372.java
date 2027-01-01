package irvine.oeis.a249;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a074.A074292;
import irvine.oeis.a156.A156257;

/**
 * A249372 Numbers k such that A156257(k) != A074292(k).
 * @author Gregory Morse
 */
public class A249372 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A249372() {
    super(1, 1, new Combiner(new A156257(), new A074292(), Combiner.SUBTRACT), v -> !v.isZero());
  }
}
