package irvine.oeis.a387;

import irvine.oeis.FilterSequence;
import irvine.oeis.a228.A228058;

/**
 * A387404 Numbers of the form 12*k + 1 that satisfy Euler's condition for odd perfect numbers (A228058).
 * @author Gregory Morse
 */
public class A387404 extends FilterSequence {

  /** Construct the sequence. */
  public A387404() {
    super(1, new A228058(), n -> n.mod(12) == 1);
  }
}
