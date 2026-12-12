package irvine.oeis.a395;

import irvine.oeis.FilterSequence;
import irvine.oeis.a084.A084451;

/**
 * A395048 Odd terms of A084451.
 * @author Gregory Morse
 */
public class A395048 extends FilterSequence {

  /** Construct the sequence. */
  public A395048() {
    super(1, new A084451(), ODD);
  }
}
