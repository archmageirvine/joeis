package irvine.oeis.a263;

import irvine.oeis.InverseSequence;

/**
 * A263265 Irregular triangle T(n,k), n &gt;= 0, k = 1 .. A262507(n), read by rows, where each row n lists in ascending order all integers x for which A155043(x) = n.
 * @author Gregory Morse
 */
public class A263265 extends InverseSequence {

  /** Construct the sequence. */
  public A263265() {
    super(0, 0, new A263266(), 0);
  }
}
