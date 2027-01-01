package irvine.oeis.a275;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A275317 Prime numbers of the form 100*n+57.
 * @author Gregory Morse
 */
public class A275317 extends FilterSequence {

  /** Construct the sequence. */
  public A275317() {
    super(1, new A000040(), k -> k.mod(100) == 57);
  }
}
