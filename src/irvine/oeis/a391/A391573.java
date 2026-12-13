package irvine.oeis.a391;

/**
 * A391573 a(n) is the value of quotient A048720(n,k)/k for the smallest odd k &gt; 1 for which A048720(n,k) is a multiple of k (in ordinary arithmetic), where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391573 extends A391570 {

  /** Construct the sequence. */
  public A391573() {
    super(2, false, true);
  }
}
