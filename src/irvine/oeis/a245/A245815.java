package irvine.oeis.a245;

import irvine.factor.prime.PrimeCountSieve;
import irvine.oeis.DirectSequence;
import irvine.oeis.a018.A018252;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A245815 Permutation of natural numbers induced when A245821 is restricted to nonprime numbers: a(n) = A062298(A245821(A018252(n))).
 * A062298(A245821(A018252(n))).
 * @author Gregory Morse
 */
public class A245815 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A245815() {
    super(1, new DirectTransformSequence(1, DirectSequence.create(new A245821()), new A018252()),
      n -> n.subtract(PrimeCountSieve.count(n.longValueExact())));
  }
}
