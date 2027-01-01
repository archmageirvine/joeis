package irvine.oeis.a177;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A177245 Fibonacci numbers whose decimal expansion does not contain any digit 3.
 * @author Gregory Morse
 */
public class A177245 extends FilterSequence {

  /** Construct the sequence. */
  public A177245() {
    super(1, new A000045(), (k, n) -> k != 2 && n.toString().indexOf('3') < 0);
  }
}
