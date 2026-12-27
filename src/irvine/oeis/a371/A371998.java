package irvine.oeis.a371;

import irvine.oeis.InterleaveSequence;
import irvine.oeis.a000.A000166;
import irvine.oeis.a000.A000240;

/**
 * A371998 a(n) = A000166(floor(n/2)) if n is even otherwise A000240(floor((n + 1)/2)).
 * @author Gregory Morse
 */
public class A371998 extends InterleaveSequence {

  /** Construct the sequence. */
  public A371998() {
    super(0, new A000166(), new A000240());
  }
}
