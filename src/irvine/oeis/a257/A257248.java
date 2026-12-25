package irvine.oeis.a257;

import irvine.oeis.DirectSequence;
import irvine.oeis.a080.A080791;
import irvine.oeis.a233.A233275;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A257248 a(1) = 0; and for n &gt; 1, if A079559(n) = 1, then a(n) = 1 + a(A213714(n)-1), otherwise a(n) = a(A234017(n)).
 * @author Gregory Morse
 */
public class A257248 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A257248() {
    super(1, new A233275().skip(1), DirectSequence.create(new A080791())::a);
  }
}
