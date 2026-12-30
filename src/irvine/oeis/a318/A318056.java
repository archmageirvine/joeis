package irvine.oeis.a318;

import irvine.oeis.a317.A317754;

/**
 * A318056 Let b(1) = b(2) = 1; for n &gt;= 3, b(n) = n - b(t(n)) - b(n-t(n-1)) where t = A004001. a(n) = 2*b(n) - n.
 * @author Gregory Morse
 */
public class A318056 extends A317754 {

  /** Construct the sequence. */
  public A318056() {
    super(1);
  }
}
