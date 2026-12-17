package irvine.oeis.a274;

import irvine.oeis.SumRepresentationSequence;

/**
 * A274007 Number of ordered ways to write n as x^5 + 2*y^5 + z*(3*z-1)/2 + w*(3*w+1)/2, where x,y,z,w are nonnegative integers.
 * @author Gregory Morse
 */
public class A274007 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A274007() {
    super(0, k -> k.pow(5), k -> k.pow(5).multiply(2), k -> k.multiply(k.multiply(3).subtract(1)).divide(2), k -> k.multiply(k.multiply(3).add(1)).divide(2));
  }
}
