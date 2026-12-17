package irvine.oeis.a387;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000041;

/**
 * A387134 Number of integer partitions of n whose parts do not have choosable sets of integer partitions.
 * @author Gregory Morse
 */
public class A387134 extends Combiner {

  /** Construct the sequence. */
  public A387134() {
    super(0, new A000041(), new A387328(), SUBTRACT);
  }
}
