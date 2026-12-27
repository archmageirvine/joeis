package irvine.oeis.a108;

/**
 * A108566 a(0) = 0, a(1) = a(2) = 1, a(3) = 2, a(4) = 4, a(5) = 8, for n&gt;4: a(n+1) = SORT[ a(n) + a(n-1) + a(n-2) + a(n-3) + a(n-4) + a(n-5)], where SORT places digits in ascending order and deletes 0's.
 * @author Gregory Morse
 */
public class A108566 extends A108564 {

  /** Construct the sequence. */
  public A108566() {
    super(6);
  }
}
