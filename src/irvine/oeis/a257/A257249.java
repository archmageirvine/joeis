package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.a233.A233275;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A257249 a(0) = 1, and for n &gt;= 1, if A079559(n) = 0, then a(n) = 1 + a(A234017(n)), otherwise a(n) = a(A213714(n)-1).
 * @author Gregory Morse
 */
public class A257249 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A257249() {
    super(0, new A233275(), (n, k) -> n == 0 ? Z.ONE : Z.valueOf(k.bitCount()));
  }
}
