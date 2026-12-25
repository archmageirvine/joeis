package irvine.oeis.a305;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A305462 Fixed points of A305458.
 * @author Gregory Morse
 */
public class A305462 extends FilterSequence {

  /** Construct the sequence. */
  public A305462() {
    super(1, new A001477(), n -> A305458.transform(n.longValueExact(), false).equals(n));
  }
}
