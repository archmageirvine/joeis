package irvine.oeis.a349;

import irvine.oeis.SumRepresentationSequence;

/**
 * A349246 Number of ways to write n as w^8 + x^4 + 2*y^4 + 4*z^4 + t*(t+1), where w, x, y, z, and t are nonnegative integers.
 * @author Gregory Morse
 */
public class A349246 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A349246() {
    super(0, k -> k.pow(8), k -> k.pow(4), k -> k.pow(4).multiply(2), k -> k.pow(4).multiply(4), k -> k.multiply(k.add(1)));
  }
}
