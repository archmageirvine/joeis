package irvine.oeis.a254;

import irvine.oeis.SumRepresentationSequence;

/**
 * A254629 Number of ways to write n as x^2 + y*(y+1) + z*(4*z+1) with x,y,z nonnegative integers.
 * @author Gregory Morse
 */
public class A254629 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A254629() {
    super(0, k -> k.square(), k -> k.multiply(k.add(1)), k -> k.multiply(k.multiply(4).add(1)));
  }
}
