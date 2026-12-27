package irvine.oeis.a091;

import irvine.oeis.a090.A090822;
import irvine.oeis.transform.RunLengthTransform;

/**
 * A091412 Lengths of runs in A090822.
 * @author Gregory Morse
 */
public class A091412 extends RunLengthTransform {

  /** Construct the sequence. */
  public A091412() {
    super(1, new A090822());
  }
}
