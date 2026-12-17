package irvine.oeis.a254;

import irvine.oeis.SumRepresentationSequence;

/**
 * A254631 Number of ways to write n as x*(x+1)/2 + y*(3*y+2) + z*(3*z-2) with x,y,z nonnegative integers.
 * @author Gregory Morse
 */
public class A254631 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A254631() {
    super(0, k -> k.multiply(k.add(1)).divide(2), k -> k.multiply(k.multiply(3).add(2)), k -> k.multiply(k.multiply(3).subtract(2)));
  }
}
