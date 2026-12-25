package irvine.oeis.a256;

import irvine.oeis.a005.A005875;
import irvine.oeis.a153.A153182;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A256624 a(n) = 2 * A153182(n) - A005875(n).
 * @author Gregory Morse
 */
public class A256624 extends TupleTransformSequence {

  /** Construct the sequence. */
  public A256624() {
    super(0, (n, s) -> s[1].multiply2().subtract(s[0]), "",
      new A005875(), new A153182());
  }
}
