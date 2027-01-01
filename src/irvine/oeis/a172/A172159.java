package irvine.oeis.a172;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000204;

/**
 * A172159 Nonprime Lucas numbers.
 * @author Gregory Morse
 */
public class A172159 extends FilterSequence {

  /** Construct the sequence. */
  public A172159() {
    super(1, new A000204(), n -> !n.isProbablePrime());
  }
}
