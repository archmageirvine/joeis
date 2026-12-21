package irvine.oeis.a316;

import irvine.oeis.DirectSequence;
import irvine.oeis.a091.A091194;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A316096 Numbers m such that A(m+1) = A(m) + 4, where A() = A005101() are the abundant numbers.
 * @author Gregory Morse
 */
public class A316096 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A316096() {
    super(1, new A316098(), DirectSequence.create(new A091194())::a);
  }
}
