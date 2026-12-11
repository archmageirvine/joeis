package irvine.oeis.a340;

import irvine.oeis.a005.A005843;
import irvine.oeis.a349.A349906;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A340785 Number of factorizations of 2n into even factors &gt; 1.
 * @author Gregory Morse
 */
public class A340785 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A340785() {
    super(1, new A349906(), new A005843());
  }
}
