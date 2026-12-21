package irvine.oeis.a367;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A367585 Numbers k whose multiset multiplicity kernel (in which each prime exponent becomes the least prime factor with that exponent) is different from that of all positive integers less than k.
 * @author Gregory Morse
 */
public class A367585 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A367585() {
    super(1, 1, new A367580(), new HashSet<Z>()::add);
  }
}
