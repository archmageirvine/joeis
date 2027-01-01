package irvine.oeis.a275;

import irvine.oeis.a051.A051903;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A275803 a(n) = A051903(A275725(n)); maximal cycle sizes of finite permutations listed in the order A060117 / A060118.
 * @author Gregory Morse
 */
public class A275803 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A275803() {
    super(0, new A051903(), new A275725());
  }
}
