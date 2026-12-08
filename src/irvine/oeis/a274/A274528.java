package irvine.oeis.a274;

import irvine.oeis.a269.A269526;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A274528 Square array read by antidiagonals upwards: T(n,k) = A269526(n+1,k+1) - 1, n&gt;=0, k&gt;=0.
 * @author Gregory Morse
 */
public class A274528 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A274528() {
    super(0, new A269526(), k -> k.add(-1));
  }
}
