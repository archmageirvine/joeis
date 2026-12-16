package irvine.oeis.a331;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000292;

/**
 * A331919 Number of compositions (ordered partitions) of n into distinct tetrahedral numbers.
 * @author Gregory Morse
 */
public class A331919 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A331919() {
    super(new A000292().skip());
  }
}
