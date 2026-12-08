package irvine.oeis.a220;

import irvine.math.z.Z;
import irvine.oeis.a161.A161330;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A220745 "Complement" of Pol's E-toothpick sequence after n iterations.
 * @author Gregory Morse
 */
public class A220745 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A220745() {
    super(0, new A161330(), (n, v) -> Z.valueOf(n).square().multiply(3).subtract(v));
  }
}
