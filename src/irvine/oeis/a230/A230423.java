package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A230423 a(n) = smallest natural number x such that x=n+A034968(x), or zero if no such number exists.
 * @author Gregory Morse
 */
public class A230423 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A230423() {
    super(0, new A230414(), Z::multiply2);
  }
}
