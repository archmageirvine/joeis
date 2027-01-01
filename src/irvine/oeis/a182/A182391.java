package irvine.oeis.a182;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a080.A080359;
import irvine.oeis.a104.A104272;

/**
 * A182391 Numbers n for which A104272(n) = A080359(n).
 * @author Gregory Morse
 */
public class A182391 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A182391() {
    super(1, 1, new Combiner(new A104272(), new A080359(), Combiner.SUBTRACT), 0);
  }
}
