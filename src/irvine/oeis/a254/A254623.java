package irvine.oeis.a254;

import irvine.oeis.SumRepresentationSequence;

/**
 * A254623 Number of ways to write n as x^2 + y*(3*y+1)/2 + z*(5*z+3)/2 with x,y,z nonnegative integers.
 * @author Gregory Morse
 */
public class A254623 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A254623() {
    super(0, k -> k.square(), k -> k.multiply(k.multiply(3).add(1)).divide(2), k -> k.multiply(k.multiply(5).add(3)).divide(2));
  }
}
