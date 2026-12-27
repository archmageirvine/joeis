package irvine.oeis.a108;

/**
 * A108565 a(0) = 0, a(1) = a(2) = 1, a(3) = 2, a(4) = 4, for n&gt;3: a(n+1) = SORT[ a(n) + a(n-1) + a(n-2) + a(n-3) + a(n-4)], where SORT places digits in ascending order and deletes 0's.
 * @author Gregory Morse
 */
public class A108565 extends A108564 {

  /** Construct the sequence. */
  public A108565() {
    super(5);
  }
}
