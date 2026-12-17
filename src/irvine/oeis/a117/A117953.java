package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.PartMultiplicityLimits;

/**
 * A117953 Number of partitions of n into odd parts and such that parts having size k occur at most k times.
 * @author Gregory Morse
 */
public class A117953 extends PartMultiplicityLimits {

  /** Construct the sequence. */
  public A117953() {
    super(Z::valueOf, true, true);
  }
}
