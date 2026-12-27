package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A257021 Numbers whose quarter-square representation consists of four terms.
 * @author Gregory Morse
 */
public class A257021 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A257021() {
    super(1, 0, new A257023(), t -> t.equals(Z.valueOf(4)));
  }
}
