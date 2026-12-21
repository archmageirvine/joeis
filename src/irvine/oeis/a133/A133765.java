package irvine.oeis.a133;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A133765 Primes that contain the digit 4 or the digit 9.
 * @author Gregory Morse
 */
public class A133765 extends FilterSequence {

  /** Construct the sequence. */
  public A133765() {
    super(1, new A000040(), p -> {
      final String s = p.toString();
      return s.indexOf('4') >= 0 || s.indexOf('9') >= 0;
    });
  }
}
