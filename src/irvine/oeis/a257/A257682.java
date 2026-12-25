package irvine.oeis.a257;

import irvine.oeis.PartialSumSequence;

/**
 * A257682 Partial sums of A257680: a(0) = 0; for n &gt;= 1, a(n) = A257680(n) + a(n-1).
 * @author Gregory Morse
 */
public class A257682 extends PartialSumSequence {

  /** Construct the sequence. */
  public A257682() {
    super(0, new A257680());
  }
}
