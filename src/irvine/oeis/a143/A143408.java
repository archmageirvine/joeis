package irvine.oeis.a143;

import irvine.oeis.FilterSequence;
import irvine.oeis.a321.A321713;

/**
 * A143408
 * @author Gregory Morse
 */
public class A143408 extends FilterSequence {

  /** Construct the sequence. */
  public A143408() {
    super(new A321713(), NONZERO);
  }
}
