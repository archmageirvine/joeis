package irvine.oeis.a387;

import irvine.math.z.Z;

/**
 * A387167
 * @author Gregory Morse
 */
public class A387167 extends A387164 {

  /** Construct the sequence. */
  public A387167() {
    super(Z::isOne);
  }
}
