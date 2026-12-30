package irvine.oeis.a095;

import irvine.oeis.NestedSequence;

/**
 * A095260 a(n) = A095258(A095258(n)).
 * @author Gregory Morse
 */
public class A095260 extends NestedSequence {

  /** Construct the sequence. */
  public A095260() {
    super(1, new A095258(), new A095258());
  }
}
