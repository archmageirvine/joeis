package irvine.oeis.a307;

import irvine.oeis.SumRepresentationSequence;

/**
 * A307981 Number of ways to write n as x^3 + 2*y^3 + 3*z^3 + w*(w+1)*(w+2)/6, where x,y,z,w are nonnegative integers.
 * @author Gregory Morse
 */
public class A307981 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A307981() {
    super(0, k -> k.pow(3), k -> k.pow(3).multiply(2), k -> k.pow(3).multiply(3), k -> k.multiply(k.add(1)).multiply(k.add(2)).divide(6));
  }
}
