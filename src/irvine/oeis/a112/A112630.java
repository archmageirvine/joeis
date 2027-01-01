package irvine.oeis.a112;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A112630 Squares of the form 3S + 4, where S is a semiprime.
 * @author Gregory Morse
 */
public class A112630 extends FilterSequence {

  /** Construct the sequence. */
  public A112630() {
    super(1, new SimpleTransformSequence(new A001358(), k -> k.multiply(3).add(4)), SQUARE);
  }
}
