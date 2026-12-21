package irvine.oeis.a376;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a036.A036263;

/**
 * A376656 Sorted positions of first appearances in the second differences (A036263) of consecutive primes (A000040).
 * @author Gregory Morse
 */
public class A376656 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376656() {
    super(1, 1, new A036263(), new HashSet<Z>()::add);
  }
}
