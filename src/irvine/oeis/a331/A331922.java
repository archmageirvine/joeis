package irvine.oeis.a331;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000204;

/**
 * A331922 Number of compositions (ordered partitions) of n into distinct Lucas numbers (beginning with 1).
 * @author Gregory Morse
 */
public class A331922 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A331922() {
    super(new A000204());
  }
}
