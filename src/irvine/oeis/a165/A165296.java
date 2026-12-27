package irvine.oeis.a165;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A165296 The larger member of a prime pair (p,p+10000).
 * @author Gregory Morse
 */
public class A165296 extends FilterSequence {

  /** Construct the sequence. */
  public A165296() {
    super(1, new SimpleTransformSequence(new A000040(), p -> p.add(10000)), PRIME);
  }
}
