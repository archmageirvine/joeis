package irvine.oeis.a352;

import irvine.oeis.a121.A121216;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A352935 a(n) = A121216(n) - n.
 * @author Gregory Morse
 */
public class A352935 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A352935() {
    super(1, new A121216(), (n, v) -> v.subtract(n));
  }
}
