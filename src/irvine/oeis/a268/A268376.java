package irvine.oeis.a268;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a001.A001222;
import irvine.oeis.a267.A267116;

/**
 * A268376 Numbers n for which A001222(n) &gt; A267116(n).
 * @author Gregory Morse
 */
public class A268376 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A268376() {
    super(1, 1, new Combiner(new A001222(), new A267116(), Combiner.SUBTRACT), v -> v.signum() > 0);
  }
}
