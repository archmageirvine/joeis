package irvine.oeis.a287;

import irvine.oeis.SumRepresentationSequence;

/**
 * A287616 Number of ways to write n as x*(x+1)/2 + y*(3*y+1)/2 + z*(5*z+1)/2 with x,y,z nonnegative integers.
 * @author Gregory Morse
 */
public class A287616 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A287616() {
    super(0, k -> k.multiply(k.add(1)).divide(2), k -> k.multiply(k.multiply(3).add(1)).divide(2), k -> k.multiply(k.multiply(5).add(1)).divide(2));
  }
}
