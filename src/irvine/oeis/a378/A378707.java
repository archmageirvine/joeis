package irvine.oeis.a378;

/**
 * A378707 Array read by ascending antidiagonals: A(n,k) is the total number of inner points of n-Fibonacci polyominoes with k columns, where k &gt; 0.
 * @author Gregory Morse
 */
public class A378707 extends A378704 {

  /** Construct the sequence. */
  public A378707() {
    super(Statistic.INTERIOR);
  }
}
