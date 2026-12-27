package irvine.oeis.a369;

import irvine.oeis.transform.RunLengthTransform;

/**
 * A369980 Run lengths in A369001.
 * @author Gregory Morse
 */
public class A369980 extends RunLengthTransform {

  /** Construct the sequence. */
  public A369980() {
    super(1, new A369001());
  }
}
