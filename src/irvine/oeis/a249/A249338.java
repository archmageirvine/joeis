package irvine.oeis.a249;

import irvine.oeis.a056.A056239;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A249338 Sum of prime indices in the prime factorization of A249336(n), counted with multiplicity: a(n) = A056239(A249336(n)).
 * @author Gregory Morse
 */
public class A249338 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A249338() {
    super(1, new A249336(), new A056239()::a);
  }
}
