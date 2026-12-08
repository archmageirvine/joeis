package irvine.oeis.a280;

import irvine.oeis.a032.A032742;
import irvine.oeis.a250.A250246;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A280496 a(n) = A032742(A250246(n)).
 * @author Gregory Morse
 */
public class A280496 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A280496() {
    super(new A250246(), new A032742()::a);
  }
}
