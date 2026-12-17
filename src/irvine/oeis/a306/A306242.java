package irvine.oeis.a306;

import irvine.oeis.SumRepresentationSequence;

/**
 * A306242 Number of ways to write n as x*(3x+1) + y*(3y-1) + z*(3z+2) + w*(3w-2), where x,y,z,w are nonnegative integers.
 * @author Gregory Morse
 */
public class A306242 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A306242() {
    super(0, k -> k.multiply(k.multiply(3).add(1)), k -> k.multiply(k.multiply(3).subtract(1)), k -> k.multiply(k.multiply(3).add(2)), k -> k.multiply(k.multiply(3).subtract(2)));
  }
}
