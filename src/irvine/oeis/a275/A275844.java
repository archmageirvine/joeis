package irvine.oeis.a275;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a060.A060125;
import irvine.oeis.a225.A225901;

/**
 * A275844 Numbers n for which A060125(n) &lt;&gt; A225901(n).
 * @author Gregory Morse
 */
public class A275844 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A275844() {
    super(1, 0, new Combiner(new A060125(), new A225901(), Combiner.SUBTRACT), v -> !v.isZero());
  }
}
