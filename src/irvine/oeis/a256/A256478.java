package irvine.oeis.a256;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000120;
import irvine.oeis.a233.A233277;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A256478 a(0) = 0; and for n &gt;= 1, if A079559(n) = 1, then a(n) = 1 + a(A213714(n)-1), otherwise a(n) = a(A234017(n)).
 * @author Gregory Morse
 */
public class A256478 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A256478() {
    super(0, new A233277(), DirectSequence.create(new A000120())::a);
  }
}
