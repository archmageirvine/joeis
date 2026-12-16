package irvine.oeis.a331;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000330;

/**
 * A331984 Number of compositions (ordered partitions) of n into distinct square pyramidal numbers.
 * @author Gregory Morse
 */
public class A331984 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A331984() {
    super(new A000330().skip());
  }
}
