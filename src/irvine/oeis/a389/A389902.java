package irvine.oeis.a389;

import irvine.oeis.DirectSequence;
import irvine.oeis.a025.A025480;
import irvine.oeis.a361.A361020;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A389902 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A343029(A025480(i)) = A343029(A025480(j)) and A343030(A025480(i)) = A343030(A025480(j)) for all i, j &gt;= 0.
 * @author Gregory Morse
 */
public class A389902 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A389902() {
    super(0, DirectSequence.create(new A361020()), new A025480());
  }
}
