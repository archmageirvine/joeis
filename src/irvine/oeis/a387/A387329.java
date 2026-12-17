package irvine.oeis.a387;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000041;

/**
 * A387329 Number of integer partitions of n such that it is not possible to choose a different constant integer partition of each part.
 * @author Gregory Morse
 */
public class A387329 extends Combiner {

  /** Construct the sequence. */
  public A387329() {
    super(0, new A000041(), new A387330(), SUBTRACT);
  }
}
