package irvine.oeis.a367;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A367861 Numbers k whose multiset multiplicity cokernel (in which each prime exponent becomes the greatest prime factor with that exponent) is different from that of all positive integers less than k.
 * @author Gregory Morse
 */
public class A367861 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A367861() {
    super(1, 1, new A367859(), new HashSet<Z>()::add);
  }
}
