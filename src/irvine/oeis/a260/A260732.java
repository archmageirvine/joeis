package irvine.oeis.a260;

import irvine.oeis.transform.MultiTransformSequence;

/**
 * A260732 a(n) = number of steps needed to reach zero when starting from k = n^2 and repeatedly applying the map that replaces k with k - {the least number of squares (A002828) that add up to k}.
 * @author Gregory Morse
 */
public class A260732 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A260732() {
    super(0, (self, n) -> self.s(0).add(1), "0", new A260733());
  }
}
