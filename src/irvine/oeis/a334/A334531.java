package irvine.oeis.a334;

import irvine.oeis.FilterSequence;
import irvine.oeis.a278.A278909;

/**
 * A334531 Numbers that are both binary Niven numbers and binary Smith numbers.
 * @author Gregory Morse
 */
public class A334531 extends FilterSequence {

  /** Construct the sequence. */
  public A334531() {
    super(1, new A278909(), n -> n.mod(n.bitCount()) == 0);
  }
}
