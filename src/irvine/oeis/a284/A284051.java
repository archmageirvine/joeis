package irvine.oeis.a284;

import irvine.math.z.Z;
import irvine.oeis.a240.A240751;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A284051 a(n) = A240751(n) mod n, where A240751(n) = the smallest k such that in the prime power factorization of k! there exists at least one exponent n.
 * k! there exists at least one exponent n.
 * @author Gregory Morse
 */
public class A284051 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A284051() {
    super(1, new A240751(), (n, k) -> Z.valueOf(k.mod(n)));
  }
}
