package irvine.oeis.a335;

import irvine.math.z.Z;
import irvine.oeis.a334.A334714;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A335660 a(n) = n - A334714(n).
 * @author Gregory Morse
 */
public class A335660 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A335660() {
    super(1, new A334714(), (n, v) -> Z.valueOf(n).subtract(v));
  }
}
