package irvine.oeis.a260;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a065.A065339;

/**
 * A260730 Numbers n for which A065339(n) &gt; A260728(n).
 * @author Gregory Morse
 */
public class A260730 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A260730() {
    super(1, 1, new Combiner(new A065339(), new A260728().skip(), Combiner.SUBTRACT), v -> v.signum() > 0);
  }
}
