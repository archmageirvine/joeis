package irvine.oeis.a127;

import irvine.oeis.a057.A057122;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A127302 Matula-Goebel signatures for plane binary trees encoded by A014486.
 * @author Gregory Morse
 */
public class A127302 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A127302() {
    super(0, new A057122(), A127301::signature);
  }
}
