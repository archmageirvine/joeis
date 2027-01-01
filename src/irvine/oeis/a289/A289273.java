package irvine.oeis.a289;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.a242.A242410;

/**
 * A289273 Complement of A242410.
 * @author Gregory Morse
 */
public class A289273 extends ComplementSequence {

  /** Construct the sequence. */
  public A289273() {
    super(1, Z.ONE, new A242410());
  }
}
