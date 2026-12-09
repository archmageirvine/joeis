package irvine.oeis.a255;

import irvine.oeis.transform.RunLengthTransform;

/**
 * A255054 Run lengths in A255072.
 * @author Gregory Morse
 */
public class A255054 extends RunLengthTransform {

  /** Construct the sequence. */
  public A255054() {
    super(0, new A255072());
  }
}
