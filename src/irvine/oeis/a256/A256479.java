package irvine.oeis.a256;

import irvine.oeis.DirectSequence;
import irvine.oeis.a080.A080791;
import irvine.oeis.a233.A233277;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A256479 a(1) = 0, and for n &gt; 1, if A079559(n) = 0, then a(n) = 1 + a(A234017(n)), otherwise a(n) = a(A213714(n)-1).
 * @author Gregory Morse
 */
public class A256479 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A256479() {
    super(1, new A233277().skip(1), DirectSequence.create(new A080791())::a);
  }
}
