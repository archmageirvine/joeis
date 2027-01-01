package irvine.oeis.a338;

import irvine.oeis.a002.A002808;

/**
 * A338941 a(1)=1. For n &gt;= 2, let S be the sum of all prime digits in a(1), a(2), ... a(n-1) and let C be the next nonprime number not already in the sequence. If S is a prime less than C and is not already a term of the sequence, a(n) = S. Otherwise, a(n) = C.
 * @author Gregory Morse
 */
public class A338941 extends A338938 {

  /** Construct the sequence. */
  public A338941() {
    super(new A002808(), true);
  }
}
