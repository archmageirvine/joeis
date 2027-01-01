package irvine.oeis.a230;

import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A230375 Squarefree numbers congruent to 2 or 3 mod 4.
 * @author Gregory Morse
 */
public class A230375 extends FilterSequence {

  /** Construct the sequence. */
  public A230375() {
    super(1, new A005117(), n -> n.mod(4) >= 2);
  }
}
