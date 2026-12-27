package irvine.oeis.a342;

import irvine.oeis.a324.A324608;
import irvine.oeis.transform.RunLengthTransform;

/**
 * A342937 Run lengths of A324608.
 * @author Gregory Morse
 */
public class A342937 extends RunLengthTransform {

  /** Construct the sequence. */
  public A342937() {
    super(1, new A324608());
  }
}
