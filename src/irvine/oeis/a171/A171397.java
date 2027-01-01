package irvine.oeis.a171;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A171397 Write n in base 10, but then read it as if it were written in base 11: if n = Sum_{i &gt;= 0} d_i*10^i, with 0 &lt;= d_i &lt;= 9, then a(n) = Sum_{i &gt;= 0} d_i*11^i.
 * @author Gregory Morse
 */
public class A171397 extends LambdaSequence {

  /** Construct the sequence. */
  public A171397() {
    super(0, n -> new Z(n.toString(), 11));
  }
}
