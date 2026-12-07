package irvine.oeis.a389;

import irvine.oeis.a000.A000041;
import irvine.oeis.a049.A049988;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A389811 Number of integer partitions of n whose parts are not in arithmetic progression.
 * @author Gregory Morse
 */
public class A389811 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A389811() {
    super(0, (self, n) -> self.s(0).subtract(self.s(1)), "", new A000041(), new A049988());
  }
}
