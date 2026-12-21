package irvine.oeis.a383;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000041;
import irvine.oeis.a382.A382915;

/**
 * A383013 Number of integer partitions of n having a permutation with all equal run-lengths.
 * @author Gregory Morse
 */
public class A383013 extends Combiner {

  /** Construct the sequence. */
  public A383013() {
    super(0, new A000041(), new A382915(), SUBTRACT);
  }
}
