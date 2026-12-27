package irvine.oeis.a165;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A165297 The larger member of a prime pair (p,p+100000).
 * @author Gregory Morse
 */
public class A165297 extends FilterSequence {

  /** Construct the sequence. */
  public A165297() {
    super(1, new SimpleTransformSequence(new A000040(), p -> p.add(100000)), PRIME);
  }
}
