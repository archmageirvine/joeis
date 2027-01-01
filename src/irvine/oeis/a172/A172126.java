package irvine.oeis.a172;

import irvine.oeis.FilterSequence;
import irvine.oeis.a181.A181666;

/**
 * A172126 Terms of A181666 of the form 3*k+1.
 * @author Gregory Morse
 */
public class A172126 extends FilterSequence {

  /** Construct the sequence. */
  public A172126() {
    super(1, new A181666(), n -> n.mod(3) == 1);
  }
}
