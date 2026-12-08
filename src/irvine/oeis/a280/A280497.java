package irvine.oeis.a280;

import irvine.oeis.a032.A032742;
import irvine.oeis.a249.A249817;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A280497 a(n) = A032742(A249817(n)).
 * @author Gregory Morse
 */
public class A280497 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A280497() {
    super(new A249817(), new A032742()::a);
  }
}
