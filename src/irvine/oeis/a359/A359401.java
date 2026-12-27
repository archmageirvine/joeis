package irvine.oeis.a359;

import irvine.oeis.Combiner;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a029.A029931;
import irvine.oeis.a230.A230877;

/**
 * A359401 Nonnegative integers whose sum of positions of 1's in their binary expansion is greater than the sum of positions of 1's in their reversed binary expansion, where positions in a sequence are read starting with 1 from the left.
 * @author Gregory Morse
 */
public class A359401 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A359401() {
    super(1, 0, new Combiner(0, new A230877(), new A029931(), Combiner.SUBTRACT), FilterSequence.POSITIVE);
  }
}
