package irvine.oeis.a180;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A180079 A180077(A180077(n)).
 * @author Gregory Morse
 */
public class A180079 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A180079() {
    super(0, DirectSequence.create(new A180077()), new A180077());
  }
}
