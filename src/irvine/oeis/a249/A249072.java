package irvine.oeis.a249;

import irvine.oeis.a056.A056239;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A249072 Sum of prime indices in the prime factorization of A249337(n), counted with multiplicity: a(n) = A056239(A249337(n)).
 * @author Gregory Morse
 */
public class A249072 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A249072() {
    super(1, new A249337(), new A056239()::a);
  }
}
