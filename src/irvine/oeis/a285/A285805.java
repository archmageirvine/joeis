package irvine.oeis.a285;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A285805 Prime numbers p such that 6*p-1 and 6*p+1 are composite numbers.
 * @author Gregory Morse
 */
public class A285805 extends FilterSequence {

  /** Construct the sequence. */
  public A285805() {
    super(1, new A000040(), n ->
      (!n.multiply(6).subtract(1).isProbablePrime()) && (!n.multiply(6).add(1).isProbablePrime()));
  }
}
