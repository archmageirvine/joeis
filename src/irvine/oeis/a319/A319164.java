package irvine.oeis.a319;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000041;
import irvine.oeis.a000.A000837;

/**
 * A319164 Number of integer partitions of n that are neither relatively prime nor aperiodic.
 * @author Gregory Morse
 */
public class A319164 extends Combiner {

  /** Construct the sequence. */
  public A319164() {
    super(1, new Combiner(0, new A000041(), new A000837(), SUBTRACT).skip(1), new A319179(), SUBTRACT);
  }
}
