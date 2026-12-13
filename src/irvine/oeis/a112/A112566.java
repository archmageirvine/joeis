package irvine.oeis.a112;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A112566 a(n) = (A112565(n) - 1)/n for n&gt;=1.
 * @author Gregory Morse
 */
public class A112566 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A112566() {
    super(1, new A112565().skip(), (n, v) -> v.subtract(1).divide(n));
  }
}
