package irvine.oeis.a305;

import irvine.oeis.transform.RunLengthTransform;

/**
 * A305675 Run lengths of successive equal terms in A305671.
 * @author Gregory Morse
 */
public class A305675 extends RunLengthTransform {

  /** Construct the sequence. */
  public A305675() {
    super(1, new A305671());
  }
}
