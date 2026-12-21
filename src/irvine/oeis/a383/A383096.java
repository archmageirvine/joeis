package irvine.oeis.a383;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000041;

/**
 * A383096 Number of integer partitions of n having no permutation with all equal run-sums.
 * @author Gregory Morse
 */
public class A383096 extends Combiner {

  /** Construct the sequence. */
  public A383096() {
    super(0, new A000041(), new A383098(), SUBTRACT);
  }
}
