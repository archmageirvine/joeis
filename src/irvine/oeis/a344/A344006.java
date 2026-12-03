package irvine.oeis.a344;

import irvine.oeis.a345.A345988;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A344006 a(n) = m*(m+1)/n, where A344005(n) is the smallest number m such that n divides m*(m+1).
 * @author Gregory Morse
 */
public class A344006 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A344006() {
    super(1, new A345988(), (n, v) -> v.divide(n));
  }
}
