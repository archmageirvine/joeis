package irvine.oeis.a134;

import irvine.oeis.Combiner;

/**
 * A134205 a(n) = A134204(n)+A134204(n-1).
 * @author Gregory Morse
 */
public class A134205 extends Combiner {

  /** Construct the sequence. */
  public A134205() {
    super(1, new A134204(), new A134204().skip(1), ADD);
  }
}
