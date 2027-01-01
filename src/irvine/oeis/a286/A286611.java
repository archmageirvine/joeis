package irvine.oeis.a286;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a019.A019565;
import irvine.oeis.a087.A087207;

/**
 * A286611 Numbers k for which A019565(k) &lt;= A087207(k).
 * @author Gregory Morse
 */
public class A286611 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A286611() {
    super(1, 1, new Combiner(new A019565().skip(), new A087207(), Combiner.SUBTRACT), v -> v.signum() <= 0);
  }
}
