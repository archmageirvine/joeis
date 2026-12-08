package irvine.oeis.a280;

import irvine.oeis.a032.A032742;
import irvine.oeis.a249.A249818;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A280498 a(n) = A032742(A249818(n)).
 * @author Gregory Morse
 */
public class A280498 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A280498() {
    super(new A249818(), new A032742()::a);
  }
}
