package irvine.oeis.a387;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000041;

/**
 * A387137 Number of integer partitions of n whose parts do not have choosable sets of strict integer partitions.
 * @author Gregory Morse
 */
public class A387137 extends Combiner {

  /** Construct the sequence. */
  public A387137() {
    super(0, new A000041(), new A387178(), SUBTRACT);
  }
}
