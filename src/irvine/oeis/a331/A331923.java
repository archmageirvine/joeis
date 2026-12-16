package irvine.oeis.a331;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a001.A001597;

/**
 * A331923 Number of compositions (ordered partitions) of n into distinct perfect powers.
 * @author Gregory Morse
 */
public class A331923 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A331923() {
    super(new A001597());
  }
}
