package irvine.oeis.a219;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000040;

/**
 * A219107 Number of compositions (ordered partitions) of n into distinct prime parts.
 * @author Gregory Morse
 */
public class A219107 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A219107() {
    super(new A000040());
  }
}
