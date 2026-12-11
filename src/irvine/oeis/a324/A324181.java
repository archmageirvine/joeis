package irvine.oeis.a324;

import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A324181 Lexicographically earliest sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = A324180(n) for n &gt; 1 and f(1) = -1.
 * @author Gregory Morse
 */
public class A324181 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A324181() {
    super(1, new A324180().skip().prepend(-1));
  }
}
