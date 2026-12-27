package irvine.oeis.a262;

import irvine.oeis.transform.MultiTransformSequence;

/**
 * A262905 a(n) = number of steps needed to reach zero when starting with k = n, and repeatedly replacing k with A262904(k).
 * @author Gregory Morse
 */
public class A262905 extends MultiTransformSequence {

  /** Construct the sequence. */
  public A262905() {
    super(0, (self, n) -> self.a(self.s(0).intValueExact()).add(1), "0", new A262904());
  }
}
