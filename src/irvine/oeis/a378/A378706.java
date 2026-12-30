package irvine.oeis.a378;

/**
 * A378706 Array read by ascending antidiagonals: A(n,k) is the total semiperimeter of n-Fibonacci polyominoes with k columns, where k &gt; 0.
 * @author Gregory Morse
 */
public class A378706 extends A378704 {

  /** Construct the sequence. */
  public A378706() {
    super(Statistic.SEMIPERIMETER);
  }
}
