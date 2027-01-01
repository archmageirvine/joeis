package irvine.oeis.a294;

import irvine.oeis.FilterSequence;
import irvine.oeis.a065.A065188;

/**
 * A294428 Terms of A065188 that are below the main diagonal.
 * @author Gregory Morse
 */
public class A294428 extends FilterSequence {

  /** Construct the sequence. */
  public A294428() {
    super(1, new A065188(), (n, k) -> k.intValueExact() < n);
  }
}
