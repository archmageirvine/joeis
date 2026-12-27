package irvine.oeis.a263;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A263078 a(n) = greatest k for which A155043(n+k) &lt; A155043(n); a(n) = A263077(n)-n.
 * @author Gregory Morse
 */
public class A263078 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A263078() {
    super(1, new A263077(), (n, t) -> t.subtract(n));
  }
}
