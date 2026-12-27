package irvine.oeis.a319;

import irvine.oeis.a318.A318881;

/**
 * A319344 a(n) = Product_{d|n, d&gt;1} prime(A318881(d)), where A318881(d) records the prime signature of A000010(d).
 * @author Gregory Morse
 */
public class A319344 extends A319342 {

  /** Construct the sequence. */
  public A319344() {
    super(new A318881(), 0, false, false);
  }
}
