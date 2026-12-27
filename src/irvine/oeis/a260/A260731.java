package irvine.oeis.a260;

import irvine.oeis.a002.A002828;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A260731 a(n) = Number of steps to reach 0 starting from x=n and using the iterated process: x -&gt; x - A002828(x), where A002828(x) = the least number of squares that add up to x.
 * @author Gregory Morse
 */
public class A260731 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A260731() {
    super(0, (self, n) -> self.a(n - self.s(0).intValueExact()).add(1), "0", new A002828());
  }
}
