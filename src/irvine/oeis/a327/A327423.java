package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A327423 Positive integers k such that tan(k) &lt; 0 (or equivalently, cot(k) &lt; 0).
 * @author Gregory Morse
 */
public class A327423 extends ComplementSequence {

  /** Construct the sequence. */
  public A327423() {
    super(1, Z.ONE, new A327422());
  }
}
