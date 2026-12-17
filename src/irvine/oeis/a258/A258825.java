package irvine.oeis.a258;

import irvine.oeis.a014.A014682;

/**
 * A258825 a(n) = Number of times the k-th term is equal to k in the modified Collatz trajectory of n, when counting the initial term n as the term zero: n, A014682(n), A014682(A014682(n)), ...
 * @author Gregory Morse
 */
public class A258825 extends A258772 {

  /** Construct the sequence. */
  public A258825() {
    super(new A014682(), 0);
  }
}
