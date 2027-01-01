package irvine.oeis.a171;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A171782 Binary expansion of numbers in A171781.
 * @author Gregory Morse
 */
public class A171782 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A171782() {
    super(1, new A171781(), n -> new Z(n.toString(2)));
  }
}
