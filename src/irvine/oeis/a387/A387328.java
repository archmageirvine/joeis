package irvine.oeis.a387;

import irvine.math.function.Functions;
import irvine.oeis.PartMultiplicityLimits;

/**
 * A387328 Number of integer partitions of n whose parts have choosable sets of integer partitions.
 * @author Gregory Morse
 */
public class A387328 extends PartMultiplicityLimits {

  /** Construct the sequence. */
  public A387328() {
    super(Functions.PARTITIONS::z, false, true);
  }
}
