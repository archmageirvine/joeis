package irvine.oeis.a323;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000041;

/**
 * A323656 Number of non-isomorphic multiset partitions of weight n with exactly 2 distinct vertices, or with exactly 2 (not necessarily distinct) edges.
 * @author Gregory Morse
 */
public class A323656 extends Combiner {

  /** Construct the sequence. */
  public A323656() {
    super(0, new A323655(), new A000041(), SUBTRACT);
  }
}
