package irvine.oeis.a260;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a276.A276573;

/**
 * A260733 a(n) = number of steps needed to reach zero when starting from k = (n^2)-1 and repeatedly applying the map that replaces k with k - A002828(k), where A002828(k) = the least number of squares that add up to k.
 * @author Gregory Morse
 */
public class A260733 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A260733() {
    super(1, 0, new A276573(), v -> v.add(1).isSquare());
  }
}
