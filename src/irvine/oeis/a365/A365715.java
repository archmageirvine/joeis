package irvine.oeis.a365;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A365715 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A365465(i) = A365465(j) for all i, j &gt;= 1, where A365465(n) = A356867(n) / gcd(n, A356867(n)), and A356867 is Sycamore's Doudna variant D(3).
 * @author Gregory Morse
 */
public class A365715 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A365715() {
    super(1, new A365465());
  }
}
