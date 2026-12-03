package irvine.oeis.a277;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a048.A048390;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A277047 Number obtained by concatenating the cubes of the digits of prime(n).
 * @author Gregory Morse
 */
public class A277047 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A277047() {
    super(1, DirectSequence.create(new A048390()), new A000040());
  }
}
