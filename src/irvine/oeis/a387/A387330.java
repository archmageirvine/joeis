package irvine.oeis.a387;

import irvine.math.function.Functions;
import irvine.oeis.PartMultiplicityLimits;

/**
 * A387330 Number of integer partitions of n such that it is possible to choose a different constant integer partition of each part.
 * @author Gregory Morse
 */
public class A387330 extends PartMultiplicityLimits {

  /** Construct the sequence. */
  public A387330() {
    super(Functions.SIGMA0::z, false, false);
  }
}
