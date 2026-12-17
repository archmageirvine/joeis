package irvine.oeis.a306;

import irvine.oeis.SumRepresentationSequence;

/**
 * A306260 Number of ways to write n as w*(4w+1) + x*(4x-1) + y*(4y-2) + z*(4z-3) with w,x,y,z nonnegative integers.
 * @author Gregory Morse
 */
public class A306260 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A306260() {
    super(0, k -> k.multiply(k.multiply(4).add(1)), k -> k.multiply(k.multiply(4).subtract(1)), k -> k.multiply(k.multiply(4).subtract(2)), k -> k.multiply(k.multiply(4).subtract(3)));
  }
}
