package irvine.oeis.a354;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a047.A047994;
import irvine.oeis.a344.A344005;

/**
 * A354928 Numbers k such that A047994(k) = A344005(k).
 * @author Gregory Morse
 */
public class A354928 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A354928() {
    super(1, 1, new Combiner(new A047994(), new A344005(), Combiner.SUBTRACT), 0);
  }
}
