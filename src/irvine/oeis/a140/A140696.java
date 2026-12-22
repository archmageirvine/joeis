package irvine.oeis.a140;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000005;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A140696 a(n) = the number of positive divisors of A140695(n).
 * @author Gregory Morse
 */
public class A140696 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A140696() {
    super(1, new A140695(), DirectSequence.create(new A000005())::a);
  }
}
