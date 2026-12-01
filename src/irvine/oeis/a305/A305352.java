package irvine.oeis.a305;

import irvine.oeis.a080.A080608;

/**
 * A305352 Deletable primes (A080608) under the stricter rule that leading zeros are disallowed.
 * @author Gregory Morse
 */
public class A305352 extends A080608 {

  /** Construct the sequence. */
  public A305352() {
    super(10, false, true);
  }
}
