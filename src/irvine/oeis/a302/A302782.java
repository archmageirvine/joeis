package irvine.oeis.a302;

import irvine.oeis.a052.A052331;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A302782 Inverse permutation to A302781.
 * @author Gregory Morse
 */
public class A302782 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A302782() {
    super(1, new A302845(), new A052331());
  }
}
