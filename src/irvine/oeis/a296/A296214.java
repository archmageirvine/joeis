package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.a210.A210719;

/**
 * A296214 Numbers k for which there is at least one x &lt; k such that phi(x) = phi(k).
 * @author Gregory Morse
 */
public class A296214 extends ComplementSequence {

  /** Construct the sequence. */
  public A296214() {
    super(1, Z.ONE, new A210719());
  }
}
