package irvine.oeis.a231;

import irvine.oeis.a005.A005384;

/**
 * A231966 Squarefree numbers (from A005117) with prime divisors in a 2p+1 progression.
 * @author Gregory Morse
 */
public class A231966 extends A231814 {

  /** Construct the sequence. */
  public A231966() {
    super(new A005384(), 1);
  }
}
