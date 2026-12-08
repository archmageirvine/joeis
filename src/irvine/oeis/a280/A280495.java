package irvine.oeis.a280;

import irvine.oeis.a032.A032742;
import irvine.oeis.a250.A250245;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A280495 a(n) = A032742(A250245(n)).
 * @author Gregory Morse
 */
public class A280495 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A280495() {
    super(new A250245(), new A032742()::a);
  }
}
