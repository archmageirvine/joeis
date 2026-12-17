package irvine.oeis.a387;

import irvine.math.function.Functions;
import irvine.oeis.PartMultiplicityLimits;

/**
 * A387178 Number of integer partitions of n whose parts have choosable sets of strict integer partitions.
 * @author Gregory Morse
 */
public class A387178 extends PartMultiplicityLimits {

  /** Construct the sequence. */
  public A387178() {
    super(Functions.DISTINCT_PARTITIONS::z, false, true);
  }
}
