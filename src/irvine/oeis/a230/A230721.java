package irvine.oeis.a230;

import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003071;

/**
 * A230721 Odd sorting numbers, cf. A003071.
 * @author Gregory Morse
 */
public class A230721 extends FilterSequence {

  /** Construct the sequence. */
  public A230721() {
    super(1, new A003071(), n -> n.isOdd());
  }
}
