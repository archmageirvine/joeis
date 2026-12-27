package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A257019 Numbers whose quarter-square representation consists of two terms.
 * @author Gregory Morse
 */
public class A257019 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A257019() {
    super(1, 0, new A257023(), t -> t.equals(Z.valueOf(2)));
  }
}
