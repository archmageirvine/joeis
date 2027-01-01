package irvine.oeis.a097;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A097437 Value of C in y = x^2 + 9x + C such that y is prime for all x = 0 to 5.
 * @author Gregory Morse
 */
public class A097437 extends FilterSequence {

  /** Construct the sequence. */
  public A097437() {
    super(1, new A000040(), k -> k.add(10).isProbablePrime() && k.add(22).isProbablePrime() && k.add(36).isProbablePrime() && k.add(52).isProbablePrime() && k.add(70).isProbablePrime());
  }
}
