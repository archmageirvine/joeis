package irvine.oeis.a095;

import irvine.oeis.InverseSequence;

/**
 * A095956 a(n) is the smallest initial value if function f(x)=phi(sigma(x)) is iterated and the iteration ends in a cycle of length n.
 * @author Gregory Morse
 */
public class A095956 extends InverseSequence {

  /** Construct the sequence. */
  public A095956() {
    super(1, new A095955());
  }
}
