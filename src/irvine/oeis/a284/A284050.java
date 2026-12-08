package irvine.oeis.a284;

import irvine.oeis.a240.A240751;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A284050 a(n) = floor(A240751(n) / n), where A240751(n) = the smallest k such that in the prime power factorization of k! there exists at least one exponent n.
 * factorization of k! there exists at least one exponent n.
 * @author Gregory Morse
 */
public class A284050 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A284050() {
    super(1, new A240751(), (n, k) -> k.divide(n));
  }
}
