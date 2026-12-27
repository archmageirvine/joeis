package irvine.oeis.a260;

import irvine.oeis.DifferenceSequence;

/**
 * A260734 a(n) = number of steps needed to reach (n^2)-1 when starting from k = ((n+1)^2)-1 and repeatedly applying the map that replaces k with k - A002828(k), where A002828(k) = the least number of squares that add up to k.
 * @author Gregory Morse
 */
public class A260734 extends DifferenceSequence {

  /** Construct the sequence. */
  public A260734() {
    super(1, new A260733());
  }
}
