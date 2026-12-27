package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A257020 Numbers whose quarter-square representation consists of three terms.
 * @author Gregory Morse
 */
public class A257020 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A257020() {
    super(1, 0, new A257023(), t -> t.equals(Z.valueOf(3)));
  }
}
